import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import org.apache.hadoop.io.Writable;

/**
 * Custom Writable to hold a (sum, count) pair.
 * Used by the combiner to pass partial aggregates to the reducer.
 * This avoids the incorrect-average problem with a naive combiner.
 */
public class SumCountWritable implements Writable {

    private long sum;
    private int count;

    // Default constructor required by Hadoop serialization
    public SumCountWritable() {
        this.sum = 0;
        this.count = 0;
    }

    public SumCountWritable(long sum, int count) {
        this.sum = sum;
        this.count = count;
    }

    public long getSum() {
        return sum;
    }

    public int getCount() {
        return count;
    }

    public void setSum(long sum) {
        this.sum = sum;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override
    public void write(DataOutput out) throws IOException {
        out.writeLong(sum);
        out.writeInt(count);
    }

    @Override
    public void readFields(DataInput in) throws IOException {
        sum = in.readLong();
        count = in.readInt();
    }

    @Override
    public String toString() {
        return "(" + sum + ", " + count + ")";
    }
}
