import java.io.IOException;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * Q4 Reducer: Computes average temperature per year.
 * Key is DescYearKey (sorted descending), output key is Text (year string).
 */
public class AvgTempDescReducer extends Reducer<DescYearKey, SumCountWritable, Text, DoubleWritable> {

    @Override
    protected void reduce(DescYearKey key, Iterable<SumCountWritable> values, Context context)
            throws IOException, InterruptedException {

        long totalSum = 0;
        int totalCount = 0;

        for (SumCountWritable val : values) {
            totalSum += val.getSum();
            totalCount += val.getCount();
        }

        double average = (totalSum / (double) totalCount) / 10.0;
        context.write(new Text(String.valueOf(key.getYear())),
                new DoubleWritable(average));
    }
}
