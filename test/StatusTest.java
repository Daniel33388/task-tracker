import exception.InvalidCommandException;
import model.Status;

public class StatusTest {

    void runAll() {
        TestRunner.section("Status");
        TestRunner.run("fromCliString pending returns PENDING",        this::pending);
        TestRunner.run("fromCliString in-progress returns IN_PROGRESS", this::inProgress);
        TestRunner.run("fromCliString done returns DONE",              this::done);
        TestRunner.run("fromCliString invalid throws exception",       this::invalid);
        TestRunner.run("display returns correct strings",              this::display);
    }

    void pending() {
        Assert.assertEquals(Status.PENDING, Status.fromCliString("pending"));
    }

    void inProgress() {
        Assert.assertEquals(Status.IN_PROGRESS, Status.fromCliString("in-progress"));
    }

    void done() {
        Assert.assertEquals(Status.DONE, Status.fromCliString("done"));
    }

    void invalid() {
        Assert.assertThrows(InvalidCommandException.class,
            () -> Status.fromCliString("completed"));
    }

    void display() {
        Assert.assertEquals("PENDING",     Status.PENDING.display());
        Assert.assertEquals("IN_PROGRESS", Status.IN_PROGRESS.display());
        Assert.assertEquals("DONE",        Status.DONE.display());
    }
}
