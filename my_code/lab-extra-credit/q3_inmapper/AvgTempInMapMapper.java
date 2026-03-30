import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

/**
 * Q3 In-Mapper Combining Mapper:
 * Uses a HashMap to aggregate (sum, count) per year within each mapper.
 * Emits aggregated results during cleanup instead of per-record, reducing
 * the number of key-value pairs sent to the shuffle phase.
 */
public class AvgTempInMapMapper extends Mapper<LongWritable, Text, Text, SumCountWritable> {

    private static final int MISSING = 9999;

    // In-mapper combining data structures
    private HashMap<String, Long> sumMap;
    private HashMap<String, Integer> countMap;

    @Override
    protected void setup(Context context) throws IOException, InterruptedException {
        sumMap = new HashMap<>();
        countMap = new HashMap<>();
    }

    @Override
    protected void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString();
        if (line.length() < 93) {
            return;
        }

        String year = line.substring(15, 19);
        String tempStr = line.substring(87, 92);
        int temperature;

        if (tempStr.charAt(0) == '+') {
            temperature = Integer.parseInt(tempStr.substring(1));
        } else {
            temperature = Integer.parseInt(tempStr);
        }

        if (temperature == MISSING) {
            return;
        }

        char quality = line.charAt(92);
        if (quality == '0' || quality == '1' || quality == '4'
                || quality == '5' || quality == '9') {
            // Aggregate in local HashMap instead of emitting
            sumMap.put(year, sumMap.getOrDefault(year, 0L) + temperature);
            countMap.put(year, countMap.getOrDefault(year, 0) + 1);
        }
    }

    @Override
    protected void cleanup(Context context) throws IOException, InterruptedException {
        // Emit aggregated (sum, count) pairs at the end of this mapper's input split
        for (Map.Entry<String, Long> entry : sumMap.entrySet()) {
            String year = entry.getKey();
            long sum = entry.getValue();
            int count = countMap.get(year);
            context.write(new Text(year), new SumCountWritable(sum, count));
        }
    }
}
