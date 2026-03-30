import java.io.IOException;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * Q1 Reducer: Computes the average temperature per year.
 * Input: (year, [temp1, temp2, ...])
 * Output: (year, averageTemperature)
 * Temperature is divided by 10 to convert from Celsius x 10 to Celsius.
 */
public class AvgTempReducer extends Reducer<Text, IntWritable, Text, DoubleWritable> {

    @Override
    protected void reduce(Text key, Iterable<IntWritable> values, Context context)
            throws IOException, InterruptedException {

        long sum = 0;
        int count = 0;

        for (IntWritable val : values) {
            sum += val.get();
            count++;
        }

        double average = (sum / (double) count) / 10.0;
        context.write(key, new DoubleWritable(average));
    }
}
