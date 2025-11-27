import java.util.List;

public class WorkoutType {
  private String name;
  private int caloriesPerMinute;

  public WorkoutType(String name, int caloriesPerMinute) {
      this.name = name;
      this.caloriesPerMinute = caloriesPerMinute;
  }

  public String getName() {
      return name;
  }

  public int getCaloriesPerMinute() {
      return caloriesPerMinute;
  }

  @Override
  public String toString() {
      return name + " (" + caloriesPerMinute + " калорий/мин)";
  }

}
