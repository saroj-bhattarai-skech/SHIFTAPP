
import java.time.Duration;
import java.time.LocalTime;

public class Shift {
    private String date;
    private LocalTime start;
    private LocalTime end;

    public Shift(String date, LocalTime start, LocalTime end) {
        this.date = date;
        this.start = start;
        this.end = end;
    }

    public String getDate() {
        return date;
    }

    public double getHours() {
        return Duration.between(start, end).toMinutes() / 60.0;
    }
}
