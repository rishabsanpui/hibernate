package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("Starting JPA...");

        TaskDao dao = new TaskDao();

        // ===== CREATE =====
        Task task1 = new Task();
        task1.setTask("Learn Hibernate");
        task1.setDescription("Understand JPA and ORM");

        TaskDto created = dao.create(task1);
        System.out.println("Created -> " + created);


        // ===== READ =====
        TaskDto readTask = dao.read(created.getId());
        System.out.println("Read -> " + readTask);


        // ===== UPDATE =====
        TaskDto updated = dao.update(
                created.getId(),
                "Learn Hibernate Deeply",
                "Study entity lifecycle and dirty checking"
        );
        System.out.println("Updated -> " + updated);


        // ===== GET ALL =====
        List<TaskDto> allTasks = dao.getAllTask();
        System.out.println("All Tasks:");
        for (TaskDto t : allTasks) {
            System.out.println(t);
        }


        // ===== DELETE =====
        dao.delete(created.getId());
        System.out.println("After delete:");
        System.out.println(dao.read(created.getId())); // should print null


        // ===== CLOSE CONNECTION =====
        dao.close();

        System.out.println("Finished Successfully");
    }
}