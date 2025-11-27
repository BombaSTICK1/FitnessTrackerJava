

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class WorkoutManager {
    private List<Workout> workouts = new ArrayList<>();
    private List<WorkoutListener> listeners = new ArrayList<>();

    public void addWorkout(Workout workout) {
        workouts.add(workout);
    }

    public int getTotalCaloriesBurned() {
        return workouts.stream().mapToInt(Workout::calculateCaloriesBurned).sum();
    }

    public List<Workout> getWorkouts() {
        return workouts;
    }

    public void setWorkouts(List<Workout> workouts) {
        this.workouts = workouts;
    }

    public List<Workout> getWorkoutsByDate(LocalDate date) {
        return workouts.stream()
                .filter(workout -> workout.getDate().equals(date))
                .collect(Collectors.toList());
    }
    

    public int getCaloriesBurnedByDate(LocalDate date) {
        return getWorkoutsByDate(date).stream()
                .mapToInt(Workout::calculateCaloriesBurned)
                .sum();
    }

     // Тренировки за неделю
    public List<Workout> getWorkoutsForWeek(LocalDate startOfWeek) {
        LocalDate endOfWeek = startOfWeek.plusDays(6);
        return workouts.stream()
                .filter(workout -> !workout.getDate().isBefore(startOfWeek) && !workout.getDate().isAfter(endOfWeek))
                .collect(Collectors.toList());
    }

    public int getCaloriesBurnedForWeek(LocalDate startOfWeek) {
        return getWorkoutsForWeek(startOfWeek).stream()
                .mapToInt(Workout::calculateCaloriesBurned)
                .sum();
    }

    // Тренировки за месяц
    public List<Workout> getWorkoutsForMonth(YearMonth month) {
        return workouts.stream()
                .filter(workout -> YearMonth.from(workout.getDate()).equals(month))
                .collect(Collectors.toList());
    }

    public int getCaloriesBurnedForMonth(YearMonth month) {
        return getWorkoutsForMonth(month).stream()
                .mapToInt(Workout::calculateCaloriesBurned)
                .sum();
    }

    public List<Workout> getWorkoutsForCurrentWeek() {
      LocalDate today = LocalDate.now();
      LocalDate startOfWeek = today.minusDays(today.getDayOfWeek().getValue() - 1); // Начало недели (понедельник)
      return getWorkoutsForWeek(startOfWeek);
  }
  
  public int getCaloriesBurnedForCurrentWeek() {
      LocalDate today = LocalDate.now();
      LocalDate startOfWeek = today.minusDays(today.getDayOfWeek().getValue() - 1);
      return getCaloriesBurnedForWeek(startOfWeek);
  }
  
  public List<Workout> getWorkoutsForCurrentMonth() {
      YearMonth currentMonth = YearMonth.now();
      return getWorkoutsForMonth(currentMonth);
  }
  
  public int getCaloriesBurnedForCurrentMonth() {
      YearMonth currentMonth = YearMonth.now();
      return getCaloriesBurnedForMonth(currentMonth);
  }
  
  public interface WorkoutListener {
    void onWorkoutAdded(Workout workout);
}

  public void addWorkoutListener(WorkoutListener listener) {
    listeners.add(listener);
  }

  
  
}
