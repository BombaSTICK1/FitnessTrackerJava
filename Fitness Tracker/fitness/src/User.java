
public class User {
    private String name;
    private int dailyCalorieGoal;

    public User(String name, int dailyCalorieGoal) {
        this.name = name;
        this.dailyCalorieGoal = dailyCalorieGoal;
    }

    public int getDailyCalorieGoal() {
        return dailyCalorieGoal;
    }

    public void setDailyCalorieGoal(int dailyCalorieGoal) {
        this.dailyCalorieGoal = dailyCalorieGoal;
    }

    public String getName() {
        return name;
    }
}
