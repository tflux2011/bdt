import java.io.IOException;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * Q3 Reducer: Computes the final average temperature per year from (sum, count)
 * pairs.
 */
public class AvgTempInMapReducer extends Reducer<Text, SumCountWritable, Text, DoubleWritable> {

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
