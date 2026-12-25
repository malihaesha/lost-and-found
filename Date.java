import java.io.Serializable;

public class Date implements Serializable {
    private int day, month, year;

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public String toString() {
        return String.format("%02d-%02d-%d", day, month, year);
    }
}