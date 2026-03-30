import java.io.IOException;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

/**
 * Q1 Mapper: Emits (year, temperature) for each valid NCDC record.
 * Temperature is in degrees Celsius x 10 (integer).
 * Quality codes 0, 1, 4, 5, 9 indicate good data.
 */
public class AvgTempMapper extends Mapper<LongWritable, Text, Text, IntWritable> {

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

        // Parse temperature (format: +0203 or -0078)
        if (tempStr.charAt(0) == '+') {
            temperature = Integer.parseInt(tempStr.substring(1));
        } else {
            temperature = Integer.parseInt(tempStr);
        }

        // Check for missing value
        if (temperature == MISSING) {
            return;
        }

        // Check quality code at position 92
        char quality = line.charAt(92);
        if (quality == '0' || quality == '1' || quality == '4'
                || quality == '5' || quality == '9') {
            context.write(new Text(year), new IntWritable(temperature));
        }
    }
}
