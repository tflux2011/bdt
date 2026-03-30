import java.io.IOException;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * Q2 Reducer: Computes the final average temperature per year from partial
 * (sum, count) pairs.
 * Input: (year, [SumCountWritable(s1,c1), SumCountWritable(s2,c2), ...])
 * Output: (year, averageTemperature)
 */
public class AvgTempCombinerReducer extends Reducer<Text, SumCountWritable, Text, DoubleWritable> {

    @Override
    protected void reduce(Text key, Iterable<SumCountWritable> values, Context context)
            throws IOException, InterruptedException {

        long totalSum = 0;
        int totalCount = 0;

        for (SumCountWritable val : values) {
            totalSum += val.getSum();
            totalCount += val.getCount();
        }

        double average = (totalSum / (double) totalCount) / 10.0;
        context.write(key, new DoubleWritable(average));
    }
}
