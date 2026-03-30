import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

/**
 * Q4 Driver: In-mapper combining with descending year sort.
 * Uses DescYearKey (WritableComparable) to sort years in descending order.
 */
public class AvgTempDescDriver {

    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.err.println("Usage: AvgTempDescDriver <input path> <output path>");
            System.exit(1);
        }

        Configuration conf = new Configuration();
        Job job = Job.getInstance(conf, "Average Temperature - Descending Year");

        job.setJarByClass(AvgTempDescDriver.class);
        job.setMapperClass(AvgTempDescMapper.class);
        job.setReducerClass(AvgTempDescReducer.class);

        // Mapper output types
        job.setMapOutputKeyClass(DescYearKey.class);
        job.setMapOutputValueClass(SumCountWritable.class);

        // Final output types
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(DoubleWritable.class);

        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
