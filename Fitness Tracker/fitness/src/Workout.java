import javafx.beans.property.*;
import java.io.Serializable;
import java.time.LocalDate;

public class Workout implements Serializable {
    private static final long serialVersionUID = 1L;

    private final StringProperty type;
    private final IntegerProperty duration; // in minutes
    private final IntegerProperty caloriesPerMinute;
    private final ObjectProperty<LocalDate> date; // Дата тренировки

    public Workout(String type, int duration, int caloriesPerMinute, LocalDate date) {
        this.type = new SimpleStringProperty(type);
        this.duration = new SimpleIntegerProperty(duration);
        this.caloriesPerMinute = new SimpleIntegerProperty(caloriesPerMinute);
        this.date = new SimpleObjectProperty<>(date);
    }

    // Calculate calories burned
    public int calculateCaloriesBurned() {
        return getDuration() * getCaloriesPerMinute();
    }
    

    // Getters and setters for type
    public String getType() {
        return type.get();
    }

    public void setType(String type) {
        this.type.set(type);
    }

    public StringProperty typeProperty() {
        return type;
    }

    // Getters and setters for duration
    public int getDuration() {
        return duration.get();
    }

    public void setDuration(int duration) {
        this.duration.set(duration);
    }

    public IntegerProperty durationProperty() {
        return duration;
    }

    // Getters and setters for caloriesPerMinute
    public int getCaloriesPerMinute() {
        return caloriesPerMinute.get();
    }

    public void setCaloriesPerMinute(int caloriesPerMinute) {
        this.caloriesPerMinute.set(caloriesPerMinute);
    }

    public IntegerProperty caloriesPerMinuteProperty() {
        return caloriesPerMinute;
    }

    // Getters and setters for date
    public LocalDate getDate() {
        return date.get();
    }

    public void setDate(LocalDate date) {
        this.date.set(date);
    }

    public ObjectProperty<LocalDate> dateProperty() {
        return date;
    }

    // Методы для получения обычных данных
    public String getTypeValue() {
        return type.get();
    }

    public int getDurationValue() {
        return duration.get();
    }

    public int getCaloriesPerMinuteValue() {
        return caloriesPerMinute.get();
    }

    public LocalDate getDateValue() {
        return date.get();
    }

    @Override
    public String toString() {
        return getDate() + " - " + getType() + ": " + getDuration() + " минуты, " + calculateCaloriesBurned() + "калорий сожжено";
    }


}
