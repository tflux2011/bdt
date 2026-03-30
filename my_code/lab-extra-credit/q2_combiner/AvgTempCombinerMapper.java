import java.io.IOException;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

/**
 * Q2 Mapper: Emits (year, SumCountWritable(temperature, 1)) for each valid
 * record.
 */
public class AvgTempCombinerMapper extends Mapper<LongWritable, Text, Text, SumCountWritable> {

    private static final int MISSING = 9999;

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
            context.write(new Text(year), new SumCountWritable(temperature, 1));
        }
    }
}
