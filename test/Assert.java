import java.util.Objects;

public class Assert {

    public static void assertEquals(long expected, long actual) {
        if (expected != actual) {
            throw new AssertionError("Expected: <" + expected + "> but was: <" + actual + ">");
        }
    }

    public static void assertEquals(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("Expected: <" + expected + "> but was: <" + actual + ">");
        }
    }

    public static void assertTrue(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static <T extends Throwable> T assertThrows(Class<T> expectedType, Runnable action) {
        try {
            action.run();
        } catch (Throwable t) {
            if (expectedType.isInstance(t)) return expectedType.cast(t);
            throw new AssertionError(
                "Expected " + expectedType.getSimpleName() +
                " but got " + t.getClass().getSimpleName() + ": " + t.getMessage()
            );
        }
        throw new AssertionError(
            "Expected " + expectedType.getSimpleName() + " to be thrown, but nothing was thrown"
        );
    }
}
