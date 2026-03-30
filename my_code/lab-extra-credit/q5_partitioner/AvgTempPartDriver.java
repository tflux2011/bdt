import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

/**
 * Q5 Driver: In-mapper combining with Custom Partitioner and 2 reducers.
 * Years < 1930 go to Reducer 0, years >= 1930 go to Reducer 1.
 * Must run in pseudo-distributed mode (partitioner won't work in local mode).
 */
public class AvgTempPartDriver {

    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.err.println("Usage: AvgTempPartDriver <input path> <output path>");
            System.exit(1);
        }

        Configuration conf = new Configuration();
        Job job = Job.getInstance(conf, "Average Temperature - Custom Partitioner");

        job.setJarByClass(AvgTempPartDriver.class);
        job.setMapperClass(AvgTempPartMapper.class);
        job.setReducerClass(AvgTempPartReducer.class);

        // Set custom partitioner
        job.setPartitionerClass(YearPartitioner.class);

        // Use 2 reducers
        job.setNumReduceTasks(2);

        // Mapper output types
        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(SumCountWritable.class);

        // Final output types
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(DoubleWritable.class);

        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
