import cli.CommandRouter;
import exception.InvalidCommandException;
import exception.StorageException;
import exception.TaskNotFoundException;
import repository.TaskRepository;
import service.TaskService;

public class Main {

    public static void main(String[] args) {
        TaskRepository repository = new TaskRepository();
        TaskService service = new TaskService(repository);
        CommandRouter router = new CommandRouter(service);

        try {
            router.dispatch(args);
        } catch (InvalidCommandException | TaskNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        } catch (StorageException e) {
            System.err.println("Storage error: " + e.getMessage());
            System.err.println("Check permissions for ~/.task-tracker/");
            System.exit(2);
        }
    }
}
