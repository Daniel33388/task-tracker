package cli;

import exception.InvalidCommandException;
import model.Priority;
import model.Status;
import service.TaskService;

public class CommandRouter {

    private final TaskService service;

    public CommandRouter(TaskService service) {
        this.service = service;
    }

    public void dispatch(String[] args) {
        if (args.length == 0) {
            throw new InvalidCommandException("Usage: task-tracker <command> [arguments]\nCommands: add, list, start, done, delete, update");
        }

        String command = args[0].toLowerCase();
        switch (command) {
            case "add"    -> handleAdd(args);
            case "list"   -> handleList(args);
            case "start"  -> handleStart(args);
            case "done"   -> handleDone(args);
            case "delete" -> handleDelete(args);
            case "update" -> handleUpdate(args);
            default -> throw new InvalidCommandException(
                "Unknown command: '" + args[0] + "'. Use: add, list, start, done, delete, update."
            );
        }
    }

    private void handleAdd(String[] args) {
        if (args.length < 4) {
            throw new InvalidCommandException(
                "Usage: add \"<title>\" \"<description>\" <ALTA|MEDIA|BAJA>"
            );
        }
        String title = args[1];
        String description = args[2];
        Priority priority = Priority.fromString(args[3]);
        service.add(title, description, priority);
    }

    private void handleList(String[] args) {
        if (args.length == 1) {
            service.list(null);
        } else {
            Status filter = Status.fromCliString(args[1]);
            service.list(filter);
        }
    }

    private void handleStart(String[] args) {
        service.start(parseId(args, "start"));
    }

    private void handleDone(String[] args) {
        service.done(parseId(args, "done"));
    }

    private void handleDelete(String[] args) {
        service.delete(parseId(args, "delete"));
    }

    private void handleUpdate(String[] args) {
        if (args.length < 2) {
            throw new InvalidCommandException("Usage: update <id> [--title \"...\"] [--desc \"...\"] [--priority <ALTA|MEDIA|BAJA>]");
        }
        int id = parseId(args, "update");
        UpdateOptions opts = new UpdateOptions();

        for (int i = 2; i < args.length - 1; i++) {
            switch (args[i].toLowerCase()) {
                case "--title"    -> { opts.title = args[++i]; }
                case "--desc"     -> { opts.description = args[++i]; }
                case "--priority" -> { opts.priority = Priority.fromString(args[++i]); }
                default -> throw new InvalidCommandException(
                    "Unknown flag '" + args[i] + "'. Valid flags: --title, --desc, --priority."
                );
            }
        }

        if (opts.isEmpty()) {
            throw new InvalidCommandException("update requires at least one of: --title, --desc, --priority.");
        }
        service.update(id, opts);
    }

    private int parseId(String[] args, String command) {
        if (args.length < 2) {
            throw new InvalidCommandException("Usage: " + command + " <id>");
        }
        try {
            int id = Integer.parseInt(args[1]);
            if (id <= 0) throw new NumberFormatException();
            return id;
        } catch (NumberFormatException e) {
            throw new InvalidCommandException(
                "Invalid id '" + args[1] + "': must be a positive integer."
            );
        }
    }
}
