import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        WorkoutManager workoutManager = new WorkoutManager();

       try {
            // Загрузка данных
            List<Workout> workouts = DataStorage.loadWorkoutsFromFile();
            // Дальше работаем с loaded workouts
            } catch (IOException | ClassNotFoundException e) {
            System.out.println("Ошибка при загрузке данных: " + e.getMessage());
        }

        System.out.println("Введите ваше имя:");
        String name = scanner.nextLine();
        System.out.println("Введите вашу цель по калориям на день:");
        int calorieGoal = scanner.nextInt();
        scanner.nextLine();

        User user = new User(name, calorieGoal);
        Statistics statistics = new Statistics(user, workoutManager);

        while (true) {
            System.out.println("\n--- Fitness Tracker ---");
            System.out.println("1. Установить цель по калориям");
            System.out.println("2. Добавить тренировку");
            System.out.println("3. Показать прогресс");
            System.out.println("4. Показать тренировки за дату");
            System.out.println("5. Показать отчёт за неделю");
            System.out.println("6. Показать отчёт за месяц");
            System.out.println("7. Показать отчёт за текущую неделю");
            System.out.println("8. Показать отчёт за текущий месяц");
            System.out.println("9. Сохранить и выйти");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.println("Введите новую цель по калориям:");
                    int newGoal = scanner.nextInt();
                    scanner.nextLine();
                    user.setDailyCalorieGoal(newGoal);
                    System.out.println("Цель обновлена!");
                }
                case 2 -> {
                    System.out.println("Введите тип тренировки (например, Бег, Плавание):");
                    String type = scanner.nextLine();
                    System.out.println("Введите продолжительность тренировки (в минутах):");
                    int duration = scanner.nextInt();
                    System.out.println("Введите калории за минуту:");
                    int caloriesPerMinute = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите дату тренировки (в формате YYYY-MM-DD):");
                    LocalDate date = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ISO_DATE);

                    Workout workout = new Workout(type, duration, caloriesPerMinute, date);
                    workoutManager.addWorkout(workout);
                    System.out.println("Тренировка добавлена: " + workout);
                }
                case 3 -> {
                    System.out.println("\n--- Ваш прогресс ---");
                    statistics.displayProgress();
                    System.out.println("\n--- Все тренировки ---");
                    workoutManager.getWorkouts().forEach(System.out::println);
                }
                case 4 -> {
                    System.out.println("Введите дату для фильтрации (в формате YYYY-MM-DD):");
                    LocalDate date = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ISO_DATE);
                    System.out.println("\n--- Тренировки за " + date + " ---");
                    workoutManager.getWorkoutsByDate(date).forEach(System.out::println);
                    System.out.println("Сожжено калорий: " + workoutManager.getCaloriesBurnedByDate(date));
                }
                case 5 -> {
                    System.out.println("Введите начало недели (в формате YYYY-MM-DD):");
                    LocalDate startOfWeek = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ISO_DATE);
                    System.out.println("\n--- Тренировки за неделю с " + startOfWeek + " ---");
                    workoutManager.getWorkoutsForWeek(startOfWeek).forEach(System.out::println);
                    System.out.println("Сожжено калорий: " + workoutManager.getCaloriesBurnedForWeek(startOfWeek));
                }
                case 6 -> {
                    System.out.println("Введите месяц для отчёта (в формате YYYY-MM):");
                    YearMonth month = YearMonth.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("yyyy-MM"));
                    System.out.println("\n--- Тренировки за " + month + " ---");
                    workoutManager.getWorkoutsForMonth(month).forEach(System.out::println);
                    System.out.println("Сожжено калорий: " + workoutManager.getCaloriesBurnedForMonth(month));
                }
                case 7 -> {
                    System.out.println("\n--- Тренировки за текущую неделю ---");
                    workoutManager.getWorkoutsForCurrentWeek().forEach(System.out::println);
                    System.out.println("Сожжено калорий: " + workoutManager.getCaloriesBurnedForCurrentWeek());
                }
                case 8 -> {
                    System.out.println("\n--- Тренировки за текущий месяц ---");
                    workoutManager.getWorkoutsForCurrentMonth().forEach(System.out::println);
                    System.out.println("Сожжено калорий: " + workoutManager.getCaloriesBurnedForCurrentMonth());
                }
                case 9 -> {
                    System.out.println("Сохранение данных...");
                    DataStorage.saveWorkoutsToFile(workoutManager.getWorkouts());
                    System.out.println("Данные сохранены. До встречи!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Неверный выбор, попробуйте снова.");
            }
        }
    }
}
