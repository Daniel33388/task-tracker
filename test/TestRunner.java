import java.io.OutputStream;
import java.io.PrintStream;

public class TestRunner {

    private static int passed = 0;
    private static int failed = 0;

    public static void run(String name, Runnable test) {
        try {
            test.run();
            System.out.println("  PASS: " + name);
            passed++;
        } catch (AssertionError | Exception e) {
            System.out.println("  FAIL: " + name + " — " + e.getMessage());
            failed++;
        }
    }

    /** Runs the given action suppressing System.out output. */
    public static void silently(Runnable r) {
        PrintStream original = System.out;
        System.setOut(new PrintStream(OutputStream.nullOutputStream()));
        try {
            r.run();
        } finally {
            System.setOut(original);
        }
    }

    public static void section(String name) {
        System.out.println("\n=== " + name + " ===");
    }

    public static void main(String[] args) {
        new PriorityTest().runAll();
        new StatusTest().runAll();
        new JsonParserTest().runAll();
        new JsonWriterTest().runAll();
        new JsonRoundTripTest().runAll();
        new TaskServiceTest().runAll();
        new CommandRouterTest().runAll();

        System.out.println();
        System.out.println("Results: " + passed + " passed, " + failed + " failed.");
        if (failed > 0) System.exit(1);
    }
}
