import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.lib.partition.HashPartitioner;

/**
 * Q5 Custom Partitioner: Routes keys to 2 reducers based on year value.
 * - Years < 1930 → Reducer 0 (partition 0)
 * - Years >= 1930 → Reducer 1 (partition 1)
 *
 * Note: Partitioner does NOT work in local mode. Must run in pseudo-distributed
 * mode.
 */
public class YearPartitioner extends HashPartitioner<Text, SumCountWritable> {

    @Override
    public int getPartition(Text key, SumCountWritable value, int numReduceTasks) {
        int year = Integer.parseInt(key.toString().trim());

        if (year < 1930) {
            return 0 % numReduceTasks;
        } else {
            return 1 % numReduceTasks;
        }
    }
}
