import cli.UpdateOptions;
import exception.TaskNotFoundException;
import model.Priority;
import model.Status;
import model.Task;
import service.TaskService;

import java.util.List;

public class TaskServiceTest {

    private InMemoryTaskRepository repo;
    private TaskService service;

    void setup() {
        repo    = new InMemoryTaskRepository();
        service = new TaskService(repo);
    }

    void runAll() {
        TestRunner.section("TaskService");
        TestRunner.run("add creates task with PENDING status",          this::addCreatesPendingTask);
        TestRunner.run("add assigns sequential ids",                    this::addAssignsSequentialIds);
        TestRunner.run("start changes status to IN_PROGRESS",          this::startChangesStatus);
        TestRunner.run("done changes status to DONE",                  this::doneChangesStatus);
        TestRunner.run("delete removes task",                          this::deleteRemovesTask);
        TestRunner.run("update modifies only specified fields",        this::updateModifiesFields);
        TestRunner.run("start with invalid id throws exception",       this::startInvalidId);
        TestRunner.run("done with invalid id throws exception",        this::doneInvalidId);
        TestRunner.run("delete with invalid id throws exception",      this::deleteInvalidId);
    }

    void addCreatesPendingTask() {
        setup();
        TestRunner.silently(() -> service.add("Title", "Desc", Priority.ALTA));
        List<Task> tasks = repo.load();
        Assert.assertEquals(1,              (long) tasks.size());
        Assert.assertEquals("Title",        tasks.get(0).getTitle());
        Assert.assertEquals(Status.PENDING, tasks.get(0).getStatus());
        Assert.assertEquals(Priority.ALTA,  tasks.get(0).getPriority());
    }

    void addAssignsSequentialIds() {
        setup();
        TestRunner.silently(() -> {
            service.add("First",  "Desc", Priority.ALTA);
            service.add("Second", "Desc", Priority.MEDIA);
        });
        List<Task> tasks = repo.load();
        Assert.assertEquals(1, (long) tasks.get(0).getId());
        Assert.assertEquals(2, (long) tasks.get(1).getId());
    }

    void startChangesStatus() {
        setup();
        TestRunner.silently(() -> {
            service.add("Task", "Desc", Priority.ALTA);
            service.start(1);
        });
        Assert.assertEquals(Status.IN_PROGRESS, repo.load().get(0).getStatus());
    }

    void doneChangesStatus() {
        setup();
        TestRunner.silently(() -> {
            service.add("Task", "Desc", Priority.ALTA);
            service.done(1);
        });
        Assert.assertEquals(Status.DONE, repo.load().get(0).getStatus());
    }

    void deleteRemovesTask() {
        setup();
        TestRunner.silently(() -> {
            service.add("Task", "Desc", Priority.ALTA);
            service.delete(1);
        });
        Assert.assertEquals(0, (long) repo.load().size());
    }

    void updateModifiesFields() {
        setup();
        TestRunner.silently(() -> service.add("Original", "Desc", Priority.ALTA));
        UpdateOptions opts = new UpdateOptions();
        opts.title    = "Updated";
        opts.priority = Priority.BAJA;
        TestRunner.silently(() -> service.update(1, opts));
        Task t = repo.load().get(0);
        Assert.assertEquals("Updated",    t.getTitle());
        Assert.assertEquals(Priority.BAJA, t.getPriority());
        Assert.assertEquals("Desc",        t.getDescription()); // unchanged
    }

    void startInvalidId() {
        setup();
        Assert.assertThrows(TaskNotFoundException.class,
            () -> TestRunner.silently(() -> service.start(99)));
    }

    void doneInvalidId() {
        setup();
        Assert.assertThrows(TaskNotFoundException.class,
            () -> TestRunner.silently(() -> service.done(99)));
    }

    void deleteInvalidId() {
        setup();
        Assert.assertThrows(TaskNotFoundException.class,
            () -> TestRunner.silently(() -> service.delete(99)));
    }
}
