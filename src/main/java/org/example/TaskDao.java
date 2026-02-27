package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class TaskDao {
    private EntityManagerFactory emf;
    private EntityManager em;

    public TaskDao() {
        this.emf = Persistence.createEntityManagerFactory("taskPU");
        this.em = emf.createEntityManager();
    }

    public TaskDto create(Task task) {
        try {
            em.getTransaction().begin();
            em.persist(task);
            em.getTransaction().commit();
            System.out.println("Task created succssfully with id: "+task.getId());
            return convertToDto(task);
        }
        catch (Exception e) {
            if(em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Error creating task: " + e.getMessage());
            return null;
        }
    }

    private TaskDto convertToDto(Task task) {
        return new TaskDto(task.getId(),task.getTask(),task.getDescription());
    }

    public TaskDto read(Long id) {
        try {
            Task ans = em.find(Task.class,id);
            if(ans!= null) {
                return convertToDto(ans);
            }
            else {
                System.out.println("Task not found with id -> "+id);
                return null;
            }
        }
        catch (Exception e) {
            System.out.println("Error reading task: "+e.getMessage());
            return null;
        }
    }

    public void delete(long id) {
        try {
            em.getTransaction().begin();

            Task task = em.find(Task.class, id);
            if (task != null) {
                em.remove(task);
                em.getTransaction().commit();
                System.out.println("Entity deleted successfully");
            } else {
                System.out.println("Task not found with id -> " + id);
                em.getTransaction().rollback();
            }

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Error deleting task: " + e.getMessage());
        }
    }
    public TaskDto update(long id,String task,String description) {
        try {
            em.getTransaction().begin();
            Task t = em.find(Task.class, id);
            t.setTask(task);
            t.setDescription(description);
            em.getTransaction().commit();
            return convertToDto(t);
        }
        catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Task not found with with id -> " + id);
            return null;
        }

    }

    public List<TaskDto> getAllTask() {
        List<TaskDto> list = new ArrayList<>();
        try {
            List<Task> task = em.createQuery("SELECT t FROM Task t",Task.class).getResultList();

            for(Task t:task) {
                list.add(convertToDto(t));
            }

            return list;
        }
        catch (Exception e) {
            System.out.println("Error -> "+ e.getMessage());
            return null;
        }
    }



    public void close() {
        if(em.isOpen()) {
            em.close();
        }
        if(emf.isOpen()) {
            emf.close();
        }
        System.out.println("Database Connection is closed");
    }

}
