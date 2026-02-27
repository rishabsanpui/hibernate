package org.example;

public class TaskDto {
    private long id;
    private String task;
    private String description;

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskDto() {
    }

    public TaskDto(long id, String task, String description) {
        this.id = id;
        this.task = task;
        this.description = description;
    }

    @Override
    public String toString() {
        return "TaskDto{" +
                "id=" + id +
                ", task='" + task + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
