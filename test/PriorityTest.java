import exception.InvalidCommandException;
import model.Priority;

public class PriorityTest {

    void runAll() {
        TestRunner.section("Priority");
        TestRunner.run("fromString ALTA returns ALTA",          this::fromStringAlta);
        TestRunner.run("fromString lowercase returns enum",     this::fromStringLowercase);
        TestRunner.run("fromString mixed case returns enum",    this::fromStringMixedCase);
        TestRunner.run("fromString invalid throws exception",   this::fromStringInvalid);
    }

    void fromStringAlta() {
        Assert.assertEquals(Priority.ALTA, Priority.fromString("ALTA"));
    }

    void fromStringLowercase() {
        Assert.assertEquals(Priority.MEDIA, Priority.fromString("media"));
        Assert.assertEquals(Priority.BAJA,  Priority.fromString("baja"));
    }

    void fromStringMixedCase() {
        Assert.assertEquals(Priority.ALTA, Priority.fromString("Alta"));
    }

    void fromStringInvalid() {
        InvalidCommandException ex = Assert.assertThrows(
            InvalidCommandException.class,
            () -> Priority.fromString("URGENTE")
        );
        Assert.assertTrue(ex.getMessage().contains("URGENTE"), "message should contain the invalid value");
    }
}
