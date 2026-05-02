package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Task;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class MainAppController {

    @FXML private ListView<Task> taskListView;
    @FXML private Label totalTasksLabel;

    @FXML private TextField titleField;
    @FXML private ComboBox<String> statusComboBox;
    @FXML private TextField addedByField;
    @FXML private DatePicker datePicker;

    private Map<Integer, Task> taskMap = new HashMap<>();
    private int nextId = 1;

    @FXML
    public void initialize() {
        statusComboBox.getItems().addAll("open", "closed");
        loadTasksFromCSV();
        updateUI();
    }

    private void updateTaskCount() {
        long count = taskListView.getItems().stream()
                .filter(t -> t.getId() != -1)
                .count();
        totalTasksLabel.setText("Total Tasks: " + count);
    }

    private void loadTasksFromCSV() {
        try {
            Path path = Paths.get("src/data/tasks.csv");
            if (Files.exists(path)) {
                Files.lines(path)
                        .skip(1)
                        .map(line -> line.split(","))
                        .forEach(arr -> {
                            int id = Integer.parseInt(arr[0].trim());
                            Task task = new Task(id, arr[1].trim(), arr[2].trim().toLowerCase(), arr[3].trim(), LocalDate.parse(arr[4].trim()));
                            taskMap.put(id, task);
                            if (id >= nextId) nextId = id + 1;
                        });
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to load tasks from file.");
        }
    }


    @FXML
    public void handleAddTask() {
        String title = titleField.getText().trim();
        String status = statusComboBox.getValue();
        String addedBy = addedByField.getText().trim();
        LocalDate date = datePicker.getValue();

        if (title.isEmpty() || status == null || addedBy.isEmpty() || date == null) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "All fields are required!");
            return;
        }

        Task newTask = new Task(nextId++, title, status, addedBy, date);
        taskMap.put(newTask.getId(), newTask);

        updateUI();
        clearFields();


        showAlert(Alert.AlertType.INFORMATION, "Success", "Task added successfully.");
    }

    @FXML
    public void updateUI() {
        taskListView.getItems().clear();
        taskMap.values().forEach(taskListView.getItems()::add);
        updateTaskCount();
    }

    @FXML
    public void showTasksByAli() {
        taskListView.getItems().clear();
        taskListView.getItems().add(Task.createHeader("Tasks by Ali (Sorted)"));
        taskMap.values().stream()
                .filter(t -> t.getAddedBy().equalsIgnoreCase("Ali"))
                .sorted(Comparator.comparing(Task::getId))
                .forEach(taskListView.getItems()::add);
        updateTaskCount();
    }

    @FXML
    public void showEarliestFourTasks() {
        taskListView.getItems().clear();
        taskListView.getItems().add(Task.createHeader("Earliest 4 Tasks"));
        taskMap.values().stream()
                .sorted(Comparator.comparing(Task::getCreationDate))
                .limit(4)
                .forEach(taskListView.getItems()::add);
        updateTaskCount();
    }

    @FXML
    public void showTasksStartsA_7Chars() {
        taskListView.getItems().clear();
        taskListView.getItems().add(Task.createHeader("Title starts with 'a' (7 chars)"));
        taskMap.values().stream()
                .filter(t -> t.getTitle().toLowerCase().startsWith("a") && t.getTitle().length() == 7)
                .forEach(taskListView.getItems()::add);
        updateTaskCount();
    }



    @FXML
    public void showMostActiveUser() {
        taskMap.values().stream()
                .collect(Collectors.groupingBy(Task::getAddedBy, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .ifPresent(entry -> showAlert(Alert.AlertType.INFORMATION, "Most Active Contributor",
                        "User: " + entry.getKey() + "\nTasks count: " + entry.getValue()));
    }

    @FXML
    public void showStatusCounts() {
        Map<String, Long> statusCounts = taskMap.values().stream()
                .collect(Collectors.groupingBy(Task::getStatus, Collectors.counting()));

        long open = statusCounts.getOrDefault("open", 0L);
        long closed = statusCounts.getOrDefault("closed", 0L);

        showAlert(Alert.AlertType.INFORMATION, "Status Count", "Open Tasks: " + open + "\nClosed Tasks: " + closed);
    }

    @FXML
    public void showSamiTasksCount() {
        long count = taskMap.values().stream()
                .filter(t -> t.getAddedBy().equalsIgnoreCase("Sami"))
                .count();

        showAlert(Alert.AlertType.INFORMATION, "Sami's Tasks", "Total tasks added by Sami: " + count);
    }

    private void clearFields() {
        titleField.clear();
        statusComboBox.getSelectionModel().clearSelection();
        addedByField.clear();
        datePicker.setValue(null);
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}