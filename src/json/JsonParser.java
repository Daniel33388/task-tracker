package json;

import model.Priority;
import model.Status;
import model.Task;

import java.util.ArrayList;
import java.util.List;

public class JsonParser {

    public List<Task> parse(String json) {
        List<Task> tasks = new ArrayList<>();
        if (json == null || json.isBlank()) return tasks;

        String trimmed = json.trim();
        if (!trimmed.startsWith("[")) return tasks;

        List<String> blocks = extractObjectBlocks(trimmed);
        for (String block : blocks) {
            tasks.add(parseTask(block));
        }
        return tasks;
    }

    private List<String> extractObjectBlocks(String json) {
        List<String> blocks = new ArrayList<>();
        int depth = 0;
        int start = -1;

        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '{') {
                if (depth == 0) start = i;
                depth++;
            } else if (c == '}') {
                depth--;
                if (depth == 0 && start != -1) {
                    blocks.add(json.substring(start, i + 1));
                    start = -1;
                }
            }
        }
        return blocks;
    }

    private Task parseTask(String block) {
        Task task = new Task();
        task.setId((int) parseLong(block, "id"));
        task.setTitle(parseString(block, "title"));
        task.setDescription(parseString(block, "description"));
        task.setPriority(Priority.valueOf(parseRaw(block, "priority")));
        task.setStatus(Status.valueOf(parseRaw(block, "status")));
        task.setCreatedAt(parseLong(block, "createdAt"));
        task.setUpdatedAt(parseLong(block, "updatedAt"));
        return task;
    }

    // Extracts a quoted string value for the given key.
    private String parseString(String block, String key) {
        String marker = "\"" + key + "\"";
        int keyIdx = block.indexOf(marker);
        if (keyIdx == -1) return "";

        int colonIdx = block.indexOf(':', keyIdx + marker.length());
        if (colonIdx == -1) return "";

        // Find opening quote
        int openQuote = block.indexOf('"', colonIdx + 1);
        if (openQuote == -1) return "";

        // Find closing quote, respecting escapes
        StringBuilder sb = new StringBuilder();
        for (int i = openQuote + 1; i < block.length(); i++) {
            char c = block.charAt(i);
            if (c == '\\' && i + 1 < block.length()) {
                char next = block.charAt(i + 1);
                if (next == '"') { sb.append('"'); i++; }
                else if (next == '\\') { sb.append('\\'); i++; }
                else if (next == 'n') { sb.append('\n'); i++; }
                else if (next == 't') { sb.append('\t'); i++; }
                else { sb.append(c); }
            } else if (c == '"') {
                break;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // Extracts a raw (unquoted) value for the given key: enums and numbers.
    private String parseRaw(String block, String key) {
        String marker = "\"" + key + "\"";
        int keyIdx = block.indexOf(marker);
        if (keyIdx == -1) return "";

        int colonIdx = block.indexOf(':', keyIdx + marker.length());
        if (colonIdx == -1) return "";

        // Skip whitespace and possible quote (for enum strings stored with quotes)
        int valueStart = colonIdx + 1;
        while (valueStart < block.length() && Character.isWhitespace(block.charAt(valueStart))) {
            valueStart++;
        }

        // If value is quoted, use parseString instead
        if (block.charAt(valueStart) == '"') {
            return parseString(block, key);
        }

        // Numeric or bare value: read until , or }
        int valueEnd = valueStart;
        while (valueEnd < block.length()) {
            char c = block.charAt(valueEnd);
            if (c == ',' || c == '}' || c == '\n' || c == '\r') break;
            valueEnd++;
        }
        return block.substring(valueStart, valueEnd).trim();
    }

    private long parseLong(String block, String key) {
        return Long.parseLong(parseRaw(block, key));
    }
}
