import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ToDoListApp {
    public static void main(String[] args) {
        Path path = Path.of("todo.txt");
        List<String> tasks = new ArrayList<>();

        if (Files.exists(path)) {
            try {
                tasks = new ArrayList<>(Files.readAllLines(path, StandardCharsets.UTF_8));
                removeEmptyLines(tasks);
            } catch (IOException e) {
                System.out.println("Error loading tasks: " + e.getMessage());
            }
        }
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("==== TODO MENU ====");
            System.out.println("1 - Show all tasks");
            System.out.println("2 - Add a new task");
            System.out.println("3 - Save and exit");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks yet.");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                    break;

                case "2":
                    System.out.print("Enter new task description: ");
                    String newTask = scanner.nextLine();
                    tasks.add(newTask);
                    removeEmptyLines(tasks);
                    break;

                case "3":
                    try {
                        Files.write(path, tasks, StandardCharsets.UTF_8);
                    } catch (IOException e) {
                        System.out.println("Error saving tasks: " + e.getMessage());
                    }
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }
    }

    public static void removeEmptyLines(List<String> tasks) {
        for (int i = tasks.size() - 1; i >= 0; i--) {
            if (tasks.get(i).trim().isEmpty()) {
                tasks.remove(i);
            }
        }
    }
}