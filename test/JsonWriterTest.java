import json.JsonWriter;
import model.Priority;
import model.Status;
import model.Task;

import java.util.List;

public class JsonWriterTest {

    private final JsonWriter writer = new JsonWriter();

    void runAll() {
        TestRunner.section("JsonWriter");
        TestRunner.run("write empty list returns []",                 this::writeEmptyList);
        TestRunner.run("write single task contains all fields",       this::writeSingleTask);
        TestRunner.run("write multiple tasks separated by comma",     this::writeMultipleTasks);
        TestRunner.run("escape double quote in title",                this::escapeDoubleQuote);
        TestRunner.run("escape backslash in description",             this::escapeBackslash);
        TestRunner.run("escape newline in title",                     this::escapeNewline);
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

    void writeEmptyList() {
        Assert.assertEquals("[]", writer.write(List.of()));
    }

    void writeSingleTask() {
        Task t = makeTask(1, "My task", "A description", Priority.ALTA, Status.PENDING);
        String json = writer.write(List.of(t));
        Assert.assertTrue(json.contains("\"id\": 1"),                   "should contain id");
        Assert.assertTrue(json.contains("\"title\": \"My task\""),      "should contain title");
        Assert.assertTrue(json.contains("\"description\": \"A description\""), "should contain description");
        Assert.assertTrue(json.contains("\"priority\": \"ALTA\""),      "should contain priority");
        Assert.assertTrue(json.contains("\"status\": \"PENDING\""),     "should contain status");
        Assert.assertTrue(json.contains("\"createdAt\": 1000"),         "should contain createdAt");
        Assert.assertTrue(json.contains("\"updatedAt\": 2000"),         "should contain updatedAt");
    }

    void writeMultipleTasks() {
        Task t1 = makeTask(1, "First",  "Desc1", Priority.ALTA, Status.PENDING);
        Task t2 = makeTask(2, "Second", "Desc2", Priority.BAJA, Status.DONE);
        String json = writer.write(List.of(t1, t2));
        Assert.assertTrue(json.startsWith("["), "should start with [");
        Assert.assertTrue(json.endsWith("]"),   "should end with ]");
        int idx1 = json.indexOf("\"id\": 1");
        int idx2 = json.indexOf("\"id\": 2");
        Assert.assertTrue(idx1 < idx2, "task 1 should appear before task 2");
        Assert.assertTrue(json.contains("},\n"), "tasks should be comma-separated");
    }

    void escapeDoubleQuote() {
        // title contains: Say "hello"  →  JSON must have: Say \"hello\"
        Task t = makeTask(1, "Say \"hello\"", "ok", Priority.MEDIA, Status.PENDING);
        String json = writer.write(List.of(t));
        Assert.assertTrue(json.contains("Say \\\"hello\\\""), "should escape quotes in title");
    }

    void escapeBackslash() {
        // description contains: path\file  →  JSON must have: path\\file
        Task t = makeTask(1, "title", "path\\file", Priority.MEDIA, Status.PENDING);
        String json = writer.write(List.of(t));
        Assert.assertTrue(json.contains("path\\\\file"), "should escape backslash in description");
    }

    void escapeNewline() {
        // title contains actual newline  →  JSON must have: \n (two chars)
        Task t = makeTask(1, "line1\nline2", "desc", Priority.MEDIA, Status.PENDING);
        String json = writer.write(List.of(t));
        Assert.assertTrue(json.contains("line1\\nline2"), "should escape newline in title");
    }
}
