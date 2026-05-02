package model;
import java.time.LocalDate;

public class Task {
    private int id;
    private String title;
    private String status;
    private String addedBy;
    private LocalDate creationDate;

    public Task(int id, String title, String status, String addedBy, LocalDate creationDate) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.addedBy = addedBy;
        this.creationDate = creationDate;
    }


    public static Task createHeader(String headerText) {
        return new Task(-1, headerText, "", "", LocalDate.now());
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getStatus() { return status; }
    public String getAddedBy() { return addedBy; }
    public LocalDate getCreationDate() { return creationDate; }

    @Override
    public String toString() {
        if (id == -1) {
            return "==== " + title + " ====";
        }
        return String.format("ID: %d | Title: %s | Status: %s | By: %s | Date: %s",
                id, title, status, addedBy, creationDate);
    }
}