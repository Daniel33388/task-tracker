package json;

import model.Task;

import java.util.List;

public class JsonWriter {

    public String write(List<Task> tasks) {
        if (tasks.isEmpty()) return "[]";

        StringBuilder sb = new StringBuilder("[\n");
        for (int i = 0; i < tasks.size(); i++) {
            sb.append(serializeTask(tasks.get(i)));
            if (i < tasks.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }

    private String serializeTask(Task t) {
        return "  {\n" +
            "    \"id\": " + t.getId() + ",\n" +
            "    \"title\": \"" + escape(t.getTitle()) + "\",\n" +
            "    \"description\": \"" + escape(t.getDescription()) + "\",\n" +
            "    \"priority\": \"" + t.getPriority().name() + "\",\n" +
            "    \"status\": \"" + t.getStatus().name() + "\",\n" +
            "    \"createdAt\": " + t.getCreatedAt() + ",\n" +
            "    \"updatedAt\": " + t.getUpdatedAt() + "\n" +
            "  }";
    }

    private String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
