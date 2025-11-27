import java.io.*;
import java.util.ArrayList;
import java.util.List;

import javafx.collections.ObservableList;

public class DataStorage {
    private static final String DEFAULT_FILE_NAME = "workouts.dat";

    public static void saveWorkoutsToFile(List<Workout> workouts) throws IOException {
        List<WorkoutSerializable> serializableWorkouts = workouts.stream()
            .map(workout -> new WorkoutSerializable(
                workout.getTypeValue(),
                workout.getDurationValue(),
                workout.getCaloriesPerMinuteValue(),
                workout.getDateValue()
            ))
            .toList();

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("workouts.dat"))) {
            oos.writeObject(serializableWorkouts);
        }
    }

    public static List<Workout> loadWorkoutsFromFile() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("workouts.dat"))) {
            List<WorkoutSerializable> serializableWorkouts = (List<WorkoutSerializable>) ois.readObject();
            return serializableWorkouts.stream()
                .map(ws -> new Workout(
                    ws.getType(),
                    ws.getDuration(),
                    ws.getCaloriesPerMinute(),
                    ws.getDate()
                ))
                .toList();
        }
    }
    
    @SuppressWarnings("unchecked")
    public static List<Workout> loadWorkoutsFromFile(String fileName) throws IOException, ClassNotFoundException {
        File file = new File(fileName);
        if (!file.exists()) {
            return new ArrayList<>(); // Если файла нет, возвращаем пустой список
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (List<Workout>) ois.readObject(); // Десериализация списка
        }
    }
}
