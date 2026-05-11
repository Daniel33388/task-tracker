package repository;

import exception.StorageException;
import json.JsonParser;
import json.JsonWriter;
import model.Task;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TaskRepository {

    private static final Path FILE_PATH =
        Path.of(System.getProperty("user.home"), ".task-tracker", "tasks.json");

    private final JsonParser parser = new JsonParser();
    private final JsonWriter writer = new JsonWriter();

    public List<Task> load() {
        if (!Files.exists(FILE_PATH)) return new java.util.ArrayList<>();
        try {
            String content = Files.readString(FILE_PATH);
            return parser.parse(content);
        } catch (IOException e) {
            throw new StorageException("Could not read tasks file: " + FILE_PATH, e);
        }
    }

    public void save(List<Task> tasks) {
        try {
            Files.createDirectories(FILE_PATH.getParent());
            Files.writeString(FILE_PATH, writer.write(tasks));
        } catch (IOException e) {
            throw new StorageException("Could not write tasks file: " + FILE_PATH, e);
        }
    }
}
