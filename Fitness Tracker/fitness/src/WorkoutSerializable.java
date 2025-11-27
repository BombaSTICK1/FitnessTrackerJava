import java.io.Serializable;
import java.time.LocalDate;

public class WorkoutSerializable implements Serializable {
    private final String type;
    private final int duration;
    private final int caloriesPerMinute;
    private final LocalDate date;

    public WorkoutSerializable(String type, int duration, int caloriesPerMinute, LocalDate date) {
        this.type = type;
        this.duration = duration;
        this.caloriesPerMinute = caloriesPerMinute;
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public int getDuration() {
        return duration;
    }

    public int getCaloriesPerMinute() {
        return caloriesPerMinute;
    }

    public LocalDate getDate() {
        return date;
    }
}
