public class Statistics {
    private User user;
    private WorkoutManager workoutManager;

    public Statistics(User user, WorkoutManager workoutManager) {
        this.user = user;
        this.workoutManager = workoutManager;
    }

    public int getRemainingCaloriesToBurn() {
        int burnedCalories = workoutManager.getTotalCaloriesBurned();
        int goal = user.getDailyCalorieGoal();
        return Math.max(0, goal - burnedCalories);
    }

    public void displayProgress() {
        int burnedCalories = workoutManager.getTotalCaloriesBurned();
        int goal = user.getDailyCalorieGoal();
        System.out.println("Суточная норма калорий: " + goal);
        System.out.println("Калорий сожжено: " + burnedCalories);
        System.out.println("Осталось до выполнения плана: " + Math.max(0, goal - burnedCalories));
    }
}
