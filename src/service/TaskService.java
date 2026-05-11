package service;

import cli.UpdateOptions;
import exception.TaskNotFoundException;
import model.Priority;
import model.Status;
import model.Task;
import repository.TaskRepository;

import java.util.List;

public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public void add(String title, String description, Priority priority) {
        List<Task> tasks = repository.load();
        int nextId = tasks.stream().mapToInt(Task::getId).max().orElse(0) + 1;
        Task task = new Task(nextId, title, description, priority);
        tasks.add(task);
        repository.save(tasks);
        System.out.println("Task #" + nextId + " created: \"" + title + "\"");
    }

    public void list(Status filter) {
        List<Task> tasks = repository.load();
        List<Task> result = tasks.stream()
            .filter(t -> filter == null || t.getStatus() == filter)
            .toList();

        if (result.isEmpty()) {
            System.out.println("No tasks found" + (filter != null ? " with status " + filter.display() : "") + ".");
            return;
        }

        System.out.println();
        for (Task t : result) {
            System.out.println(t);
            System.out.println();
        }
    }

    public void start(int id) {
        List<Task> tasks = repository.load();
        Task task = findById(tasks, id);
        task.setStatus(Status.IN_PROGRESS);
        task.touchUpdatedAt();
        repository.save(tasks);
        System.out.println("Task #" + id + " status updated to IN_PROGRESS.");
    }

    public void done(int id) {
        List<Task> tasks = repository.load();
        Task task = findById(tasks, id);
        task.setStatus(Status.DONE);
        task.touchUpdatedAt();
        repository.save(tasks);
        System.out.println("Task #" + id + " status updated to DONE.");
    }

    public void delete(int id) {
        List<Task> tasks = repository.load();
        Task task = findById(tasks, id);
        tasks.remove(task);
        repository.save(tasks);
        System.out.println("Task #" + id + " deleted.");
    }

    public void update(int id, UpdateOptions opts) {
        List<Task> tasks = repository.load();
        Task task = findById(tasks, id);
        if (opts.title != null)       task.setTitle(opts.title);
        if (opts.description != null) task.setDescription(opts.description);
        if (opts.priority != null)    task.setPriority(opts.priority);
        task.touchUpdatedAt();
        repository.save(tasks);
        System.out.println("Task #" + id + " updated successfully.");
    }

    private Task findById(List<Task> tasks, int id) {
        return tasks.stream()
            .filter(t -> t.getId() == id)
            .findFirst()
            .orElseThrow(() -> new TaskNotFoundException(id));
    }
}
