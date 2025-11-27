import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.List;

public class MainWindow extends Application {
    private WorkoutManager workoutManager;
    private User user;
    private Statistics statistics;
    private List<WorkoutType> predefinedWorkouts = List.of(
    new WorkoutType("Бег", 10),
    new WorkoutType("Плавание", 8),
    new WorkoutType("Йога", 4),
    new WorkoutType("Велоспорт", 7),
    new WorkoutType("Силовые тренировки", 9)
  );

    // Объявляем TableView
    private TableView<Workout> tableView = new TableView<>();
    private ObservableList<Workout> workoutData = FXCollections.observableArrayList();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        workoutManager = new WorkoutManager();
        user = new User("Влад", 1000); 
        statistics = new Statistics(user, workoutManager);
        loadData();

    
        primaryStage.setTitle("Fitness Tracker");
        
        
        // --- Верхний блок ---
        VBox topSection = new VBox(10);
        topSection.setPadding(new Insets(10));
        Label userInfo = new Label("Добро пожаловать, " + user.getName() + "!");
        Label calorieGoal = new Label("Цель калорий на день: " + user.getDailyCalorieGoal());
        topSection.getChildren().addAll(userInfo, calorieGoal);

        
        // --- Инициализация таблицы ---
        initializeTableView();

        // --- Нижний блок (кнопки) ---
        HBox buttonSection = new HBox(10);
        buttonSection.setPadding(new Insets(10));
        Button addWorkoutButton = new Button("Добавить тренировку");
        Button reportButton = new Button("Отчёт за неделю");
        Button monthlyReportButton = new Button("Отчёт за месяц");
        Button saveButton = new Button("Сохранить данные");
        Button searchByDateButton = new Button("Поиск тренировки по дате");
        searchByDateButton.setOnAction(event -> showWorkoutByDateDialog());
        buttonSection.getChildren().add(searchByDateButton);


        addWorkoutButton.setOnAction(event -> openAddWorkoutDialog());
        reportButton.setOnAction(event -> showReports());
        saveButton.setOnAction(event -> saveData());
        monthlyReportButton.setOnAction(event -> showMonthlyReport());

        buttonSection.getChildren().addAll(addWorkoutButton, reportButton, saveButton, monthlyReportButton);

        // --- Основной макет ---
        BorderPane mainLayout = new BorderPane();
        mainLayout.setTop(topSection);
        mainLayout.setCenter(tableView);
        mainLayout.setBottom(buttonSection);

        Scene scene = new Scene(mainLayout, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    private void initializeTableView() {
        // Создаём колонки
        TableColumn<Workout, String> typeColumn = new TableColumn<>("Тип");
        typeColumn.setCellValueFactory(cellData -> cellData.getValue().typeProperty());

        TableColumn<Workout, Number> durationColumn = new TableColumn<>("Длительность (мин)");
        durationColumn.setCellValueFactory(cellData -> cellData.getValue().durationProperty());

        TableColumn<Workout, LocalDate> dateColumn = new TableColumn<>("Дата");
        dateColumn.setCellValueFactory(cellData -> cellData.getValue().dateProperty());

        TableColumn<Workout, Number> caloriesColumn = new TableColumn<>("Калории");
        caloriesColumn.setCellValueFactory(cellData -> 
            cellData.getValue().caloriesPerMinuteProperty().multiply(cellData.getValue().durationProperty())
        );

        // Добавляем колонки в таблицу
        tableView.getColumns().addAll(typeColumn, durationColumn, dateColumn, caloriesColumn);
        tableView.setItems(workoutData);
    }

    private void openAddWorkoutDialog() {
        Stage dialog = new Stage();
        dialog.setTitle("Добавить тренировку");
    
        VBox dialogLayout = new VBox(10);
        dialogLayout.setPadding(new Insets(10));
    
        // Выпадающий список для выбора типа тренировки
        ComboBox<WorkoutType> workoutTypeComboBox = new ComboBox<>();
        workoutTypeComboBox.getItems().addAll(predefinedWorkouts);
        workoutTypeComboBox.setPromptText("Выберите тип тренировки");
    
        TextField durationField = new TextField();
        durationField.setPromptText("Длительность (в минутах)");
        DatePicker datePicker = new DatePicker(LocalDate.now());
    
        Button saveButton = new Button("Сохранить");
        saveButton.setOnAction(event -> {
            try {
                WorkoutType selectedWorkout = workoutTypeComboBox.getValue();
                if (selectedWorkout == null) {
                    showAlert("Ошибка", "Выберите тип тренировки.");
                    return;
                }
    
                int duration = Integer.parseInt(durationField.getText());
                LocalDate date = datePicker.getValue();
    
                // Создаём тренировку с выбранным типом и калориями
                Workout workout = new Workout(
                    selectedWorkout.getName(),
                    duration,
                    selectedWorkout.getCaloriesPerMinute(),
                    date
                );
    
                workoutManager.addWorkout(workout);
                workoutData.add(workout); // Добавляем тренировку в данные таблицы
                dialog.close();
            } catch (NumberFormatException e) {
                showAlert("Ошибка", "Пожалуйста, введите корректные данные.");
            }
        });
    
        dialogLayout.getChildren().addAll(
            new Label("Добавить тренировку"),
            workoutTypeComboBox,
            durationField,
            datePicker,
            saveButton
        );
    
        Scene dialogScene = new Scene(dialogLayout, 300, 250);
        dialog.setScene(dialogScene);
        dialog.show();
    }
    

    private void showReports() {
        Stage reportStage = new Stage();
        reportStage.setTitle("Отчёты");
    
        VBox reportLayout = new VBox(10);
        reportLayout.setPadding(new Insets(10));
    
        // Получаем текущую дату
        LocalDate today = LocalDate.now();
    
        // Вычисляем общие калории за текущую неделю
        int totalCaloriesThisWeek = workoutData.stream()
                .filter(workout -> !workout.getDate().isBefore(today.minusDays(7)) && !workout.getDate().isAfter(today))
                .mapToInt(Workout::calculateCaloriesBurned)
                .sum();
    
        // Вывод данных
        Label weeklyReport = new Label("Калории за последнюю неделю: " + totalCaloriesThisWeek);
    
        // Кнопка закрытия
        Button closeButton = new Button("Закрыть");
        closeButton.setOnAction(event -> reportStage.close());
    
        reportLayout.getChildren().addAll(weeklyReport, closeButton);
    
        Scene reportScene = new Scene(reportLayout, 300, 150);
        reportStage.setScene(reportScene);
        reportStage.show();
    }
    
    
    private void showMonthlyReport() {
        Stage reportStage = new Stage();
        reportStage.setTitle("Отчёт за месяц");

        VBox reportLayout = new VBox(10);
        reportLayout.setPadding(new Insets(10));

        // Вычисляем общие калории за текущий месяц
        int totalCaloriesThisMonth = workoutData.stream()
                .filter(workout -> workout.getDate().getMonth().equals(LocalDate.now().getMonth()))
                .mapToInt(Workout::calculateCaloriesBurned)
                .sum();

        // Вывод данных
        Label monthlyReport = new Label("Калории за текущий месяц: " + totalCaloriesThisMonth);

        // Кнопка закрытия
        Button closeButton = new Button("Закрыть");
        closeButton.setOnAction(event -> reportStage.close());

        reportLayout.getChildren().addAll(monthlyReport, closeButton);

        Scene reportScene = new Scene(reportLayout, 300, 150);
        reportStage.setScene(reportScene);
        reportStage.show();
    }

    private void showWorkoutByDateDialog() {
    Stage dateDialog = new Stage();
    dateDialog.setTitle("Поиск тренировки по дате");

    VBox dialogLayout = new VBox(10);
    dialogLayout.setPadding(new Insets(10));

    // Поле ввода для даты
    DatePicker datePicker = new DatePicker(LocalDate.now());

    Button searchButton = new Button("Поиск");
    searchButton.setOnAction(event -> {
        LocalDate selectedDate = datePicker.getValue();
        List<Workout> workoutsByDate = workoutManager.getWorkoutsByDate(selectedDate);

        // Открываем окно с найденными тренировками
        showWorkoutsByDate(workoutsByDate);
        dateDialog.close();
    });

    dialogLayout.getChildren().addAll(new Label("Выберите дату для поиска:"), datePicker, searchButton);

    Scene dialogScene = new Scene(dialogLayout, 300, 200);
    dateDialog.setScene(dialogScene);
    dateDialog.show();
}

private void showWorkoutsByDate(List<Workout> workoutsByDate) {
    Stage resultStage = new Stage();
    resultStage.setTitle("Тренировки за выбранную дату");

    VBox resultLayout = new VBox(10);
    resultLayout.setPadding(new Insets(10));

    if (workoutsByDate.isEmpty()) {
        resultLayout.getChildren().add(new Label("Тренировок за эту дату не найдено."));
    } else {
        workoutsByDate.forEach(workout -> resultLayout.getChildren().add(new Label(workout.toString())));
    }
    // Кнопка закрытия
    Button closeButton = new Button("Закрыть");
    closeButton.setOnAction(event -> resultStage.close());

    resultLayout.getChildren().add(closeButton);

    Scene resultScene = new Scene(resultLayout, 400, 300);
    resultStage.setScene(resultScene);
    resultStage.show();
}

    private void saveData() {
        try {
            DataStorage.saveWorkoutsToFile(workoutData);
            showAlert("Сохранение", "Данные успешно сохранены!");
        } catch (Exception e) {
            showAlert("Ошибка", "Не удалось сохранить данные: " + e.getMessage());
        }
    }

    private void loadData() {
        try {
            workoutData.addAll(DataStorage.loadWorkoutsFromFile());
        } catch (Exception e) {
            showAlert("Ошибка", "Не удалось загрузить данные: " + e.getMessage());
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
