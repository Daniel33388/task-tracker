import json.JsonParser;
import model.Priority;
import model.Status;
import model.Task;

import java.util.List;

public class JsonParserTest {

    private final JsonParser parser = new JsonParser();

    void runAll() {
        TestRunner.section("JsonParser");
        TestRunner.run("parse null returns empty list",           this::parseNullReturnsEmpty);
        TestRunner.run("parse blank returns empty list",          this::parseBlankReturnsEmpty);
        TestRunner.run("parse empty array returns empty list",    this::parseEmptyArray);
        TestRunner.run("parse single task",                       this::parseSingleTask);
        TestRunner.run("parse multiple tasks",                    this::parseMultipleTasks);
        TestRunner.run("parse string with escaped quotes",        this::parseEscapedQuotes);
        TestRunner.run("parse string with escaped backslash",     this::parseEscapedBackslash);
    }

    void parseNullReturnsEmpty() {
        Assert.assertEquals(0, (long) parser.parse(null).size());
    }

    void parseBlankReturnsEmpty() {
        Assert.assertEquals(0, (long) parser.parse("   ").size());
    }

    void parseEmptyArray() {
        Assert.assertEquals(0, (long) parser.parse("[]").size());
    }

    void parseSingleTask() {
        String json = """
            [
              {
                "id": 1,
                "title": "My task",
                "description": "Some desc",
                "priority": "ALTA",
                "status": "PENDING",
                "createdAt": 1000,
                "updatedAt": 2000
              }
            ]
            """;
        List<Task> tasks = parser.parse(json);
        Assert.assertEquals(1, (long) tasks.size());
        Task t = tasks.get(0);
        Assert.assertEquals(1,           (long) t.getId());
        Assert.assertEquals("My task",   t.getTitle());
        Assert.assertEquals("Some desc", t.getDescription());
        Assert.assertEquals(Priority.ALTA,  t.getPriority());
        Assert.assertEquals(Status.PENDING, t.getStatus());
        Assert.assertEquals(1000L, t.getCreatedAt());
        Assert.assertEquals(2000L, t.getUpdatedAt());
    }

    void parseMultipleTasks() {
        String json = """
            [
              {
                "id": 1,
                "title": "First",
                "description": "Desc1",
                "priority": "ALTA",
                "status": "PENDING",
                "createdAt": 100,
                "updatedAt": 100
              },
              {
                "id": 2,
                "title": "Second",
                "description": "Desc2",
                "priority": "BAJA",
                "status": "DONE",
                "createdAt": 200,
                "updatedAt": 300
              }
            ]
            """;
        List<Task> tasks = parser.parse(json);
        Assert.assertEquals(2,              (long) tasks.size());
        Assert.assertEquals("First",        tasks.get(0).getTitle());
        Assert.assertEquals(Priority.BAJA,  tasks.get(1).getPriority());
        Assert.assertEquals(Status.DONE,    tasks.get(1).getStatus());
    }

    void parseEscapedQuotes() {
        // JSON value: Say "hello"  →  stored as: Say \"hello\"
        String json = """
            [
              {
                "id": 1,
                "title": "Say \\"hello\\"",
                "description": "ok",
                "priority": "MEDIA",
                "status": "PENDING",
                "createdAt": 1,
                "updatedAt": 1
              }
            ]
            """;
        List<Task> tasks = parser.parse(json);
        Assert.assertEquals("Say \"hello\"", tasks.get(0).getTitle());
    }

    void parseEscapedBackslash() {
        // JSON value: path\\file  →  actual string: path\file
        String json = """
            [
              {
                "id": 1,
                "title": "path\\\\file",
                "description": "ok",
                "priority": "MEDIA",
                "status": "PENDING",
                "createdAt": 1,
                "updatedAt": 1
              }
            ]
            """;
        List<Task> tasks = parser.parse(json);
        Assert.assertEquals("path\\file", tasks.get(0).getTitle());
    }
}
