import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import org.apache.hadoop.io.WritableComparable;

/**
 * Q4: Custom WritableComparable key that sorts years in descending order.
 * Overrides compareTo to reverse the natural ordering so that
 * the latest year appears first in the output.
 */
public class DescYearKey implements WritableComparable<DescYearKey> {

    private int year;

    // Default constructor required by Hadoop serialization
    public DescYearKey() {
        this.year = 0;
    }

    public DescYearKey(int year) {
        this.year = year;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public void write(DataOutput out) throws IOException {
        out.writeInt(year);
    }

    @Override
    public void readFields(DataInput in) throws IOException {
        year = in.readInt();
    }

    /**
     * Descending order: reverse the comparison so larger years come first.
     */
    @Override
    public int compareTo(DescYearKey other) {
        return Integer.compare(other.year, this.year);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        DescYearKey that = (DescYearKey) o;
        return year == that.year;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(year);
    }

    @Override
    public String toString() {
        return String.valueOf(year);
    }
}
