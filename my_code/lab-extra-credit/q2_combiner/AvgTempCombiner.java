import java.io.IOException;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * Q2 Custom Combiner: Aggregates partial (sum, count) pairs locally on each
 * mapper node.
 * Input: (year, [SumCountWritable(s1,c1), SumCountWritable(s2,c2), ...])
 * Output: (year, SumCountWritable(totalSum, totalCount))
 */
public class AvgTempCombiner extends Reducer<Text, SumCountWritable, Text, SumCountWritable> {

    @Override
    protected void reduce(Text key, Iterable<SumCountWritable> values, Context context)
            throws IOException, InterruptedException {

        long totalSum = 0;
        int totalCount = 0;

        for (SumCountWritable val : values) {
            totalSum += val.getSum();
            totalCount += val.getCount();
        }

        context.write(key, new SumCountWritable(totalSum, totalCount));
    }
}
