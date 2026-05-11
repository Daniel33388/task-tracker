import json.JsonParser;
import json.JsonWriter;
import model.Priority;
import model.Status;
import model.Task;

import java.util.ArrayList;
import java.util.List;

public class JsonRoundTripTest {

    private final JsonParser parser = new JsonParser();
    private final JsonWriter writer = new JsonWriter();

    void runAll() {
        TestRunner.section("JsonRoundTrip");
        TestRunner.run("roundtrip empty list",                    this::roundtripEmpty);
        TestRunner.run("roundtrip single task preserves fields",  this::roundtripSingleTask);
        TestRunner.run("roundtrip multiple tasks",                this::roundtripMultipleTasks);
        TestRunner.run("roundtrip preserves special chars",       this::roundtripSpecialChars);
    }

    private Task makeTask(int id, String title, String desc, Priority p, Status s) {
        Task t = new Task();
        t.setId(id);
        t.setTitle(title);
        t.setDescription(desc);
        t.setPriority(p);
        t.setStatus(s);
        t.setCreatedAt(1000L);
        t.setUpdatedAt(2000L);
        return t;
    }

    void roundtripEmpty() {
        String json = writer.write(new ArrayList<>());
        List<Task> result = parser.parse(json);
        Assert.assertEquals(0, (long) result.size());
    }

    void roundtripSingleTask() {
        Task original = makeTask(1, "My Task", "A description", Priority.ALTA, Status.IN_PROGRESS);
        String json = writer.write(List.of(original));
        List<Task> result = parser.parse(json);
        Assert.assertEquals(1, (long) result.size());
        Task t = result.get(0);
        Assert.assertEquals(1,               (long) t.getId());
        Assert.assertEquals("My Task",       t.getTitle());
        Assert.assertEquals("A description", t.getDescription());
        Assert.assertEquals(Priority.ALTA,       t.getPriority());
        Assert.assertEquals(Status.IN_PROGRESS,  t.getStatus());
        Assert.assertEquals(1000L, t.getCreatedAt());
        Assert.assertEquals(2000L, t.getUpdatedAt());
    }

    void roundtripMultipleTasks() {
        List<Task> original = List.of(
            makeTask(1, "First",  "Desc1", Priority.ALTA,  Status.PENDING),
            makeTask(2, "Second", "Desc2", Priority.MEDIA, Status.DONE),
            makeTask(3, "Third",  "Desc3", Priority.BAJA,  Status.IN_PROGRESS)
        );
        String json = writer.write(original);
        List<Task> result = parser.parse(json);
        Assert.assertEquals(3, (long) result.size());
        for (int i = 0; i < 3; i++) {
            Assert.assertEquals((long) (i + 1), (long) result.get(i).getId());
        }
        Assert.assertEquals(Priority.MEDIA, result.get(1).getPriority());
        Assert.assertEquals(Status.DONE,    result.get(1).getStatus());
    }

    void roundtripSpecialChars() {
        Task original = makeTask(1, "Say \"hi\"", "path\\file", Priority.MEDIA, Status.PENDING);
        String json = writer.write(List.of(original));
        List<Task> result = parser.parse(json);
        Assert.assertEquals("Say \"hi\"",  result.get(0).getTitle());
        Assert.assertEquals("path\\file",  result.get(0).getDescription());
    }
}
