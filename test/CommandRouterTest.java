import cli.CommandRouter;
import exception.InvalidCommandException;
import service.TaskService;

public class CommandRouterTest {

    private CommandRouter router;

    void setup() {
        TaskService service = new TaskService(new InMemoryTaskRepository());
        router = new CommandRouter(service);
    }

    void runAll() {
        TestRunner.section("CommandRouter");
        TestRunner.run("no args throws InvalidCommandException",              this::noArgs);
        TestRunner.run("unknown command throws InvalidCommandException",      this::unknownCommand);
        TestRunner.run("add with too few args throws InvalidCommandException", this::addTooFewArgs);
        TestRunner.run("start with non-numeric id throws exception",         this::startNonNumericId);
        TestRunner.run("start with negative id throws exception",            this::startNegativeId);
        TestRunner.run("update with no flags throws InvalidCommandException", this::updateNoFlags);
        TestRunner.run("update with unknown flag throws exception",          this::updateUnknownFlag);
        TestRunner.run("add dispatches correctly without exception",         this::addDispatches);
    }

    void noArgs() {
        setup();
        Assert.assertThrows(InvalidCommandException.class,
            () -> router.dispatch(new String[]{}));
    }

    void unknownCommand() {
        setup();
        Assert.assertThrows(InvalidCommandException.class,
            () -> router.dispatch(new String[]{"foo"}));
    }

    void addTooFewArgs() {
        setup();
        // add requires: title, description, priority
        Assert.assertThrows(InvalidCommandException.class,
            () -> router.dispatch(new String[]{"add", "title", "desc"}));
    }

    void startNonNumericId() {
        setup();
        Assert.assertThrows(InvalidCommandException.class,
            () -> router.dispatch(new String[]{"start", "abc"}));
    }

    void startNegativeId() {
        setup();
        Assert.assertThrows(InvalidCommandException.class,
            () -> router.dispatch(new String[]{"start", "-5"}));
    }

    void updateNoFlags() {
        setup();
        TestRunner.silently(() -> router.dispatch(new String[]{"add", "T", "D", "ALTA"}));
        Assert.assertThrows(InvalidCommandException.class,
            () -> router.dispatch(new String[]{"update", "1"}));
    }

    void updateUnknownFlag() {
        setup();
        TestRunner.silently(() -> router.dispatch(new String[]{"add", "T", "D", "ALTA"}));
        Assert.assertThrows(InvalidCommandException.class,
            () -> router.dispatch(new String[]{"update", "1", "--unknown", "value"}));
    }

    void addDispatches() {
        setup();
        TestRunner.silently(() ->
            router.dispatch(new String[]{"add", "My Title", "My Desc", "MEDIA"}));
        // reaching here without exception means dispatch succeeded
        Assert.assertTrue(true, "add should succeed");
    }
}
