package org.owodigi.templates;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Objects;

/**
 * Notes:
 *  - Works with records (If version supports it, use this to save time; otherwise, write custom assertEquals()
 *  - With BigDecimal, use compareTo rather than equals ("1.0" != "1.00")
 *  - Careful with double arithmetic, i.e. 0.2d + 0.3d != 0.5d
 *
 * BASIC (write every time):
 *   - assertEquals(Object, Object) — the everyday assert
 *   - one test per case, main runs them all
 *
 * VARIANTS (back pocket — pull out only when a problem needs them):
 *   - assertArrayEquals  — arrays (deepEquals / Arrays.equals)
 *   - assertBigDecimalEquals — BigDecimal via compareTo
 *   - assertDoubleEquals — doubles via tolerance
 *   - assertThrows       — expected-exception tests
 *   - Point record       — record syntax + helper method practice
 */
public class CustomTestHarness {

    public static int solution() {
        return Integer.MAX_VALUE;
    }

    public static void main(String[] args) {
        test(1, "test 1");
        test(2, "test 2");
        testRecord("record test");
        System.out.println("All tests passed.");
    }

    private static void test(final int expected, final String message) {
        final int actual = solution();
        assertEquals(expected, actual, message);
    }

    // ---------- BASIC assert: one generic version covers almost everything ----------
    // Objects.equals is null-safe; primitives autobox (int -> Integer, etc.).
    private static void assertEquals(final Object expected, final Object actual, final String message) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(String.format("%s: failure; expected %s but was %s", message, expected, actual));
        }
    }

    // ---------- VARIANT: arrays ----------
    // Object / nested arrays: Arrays.deepEquals (compares contents recursively).
    private static void assertArrayEquals(final Object[] expected, final Object[] actual, final String message) {
        if (!Arrays.deepEquals(expected, actual)) {
            throw new AssertionError(String.format("%s: failure; expected %s but was %s",
                    message, Arrays.deepToString(expected), Arrays.deepToString(actual)));
        }
    }

    // Flat primitive arrays: Arrays.equals (deepEquals will not take an int[]).
    private static void assertArrayEquals(final int[] expected, final int[] actual, final String message) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(String.format("%s: failure; expected %s but was %s",
                    message, Arrays.toString(expected), Arrays.toString(actual)));
        }
    }

    // ---------- VARIANT: BigDecimal ----------
    // BigDecimal.equals is scale-sensitive (1.0 != 1.00); compareTo compares value only.
    private static void assertBigDecimalEquals(final BigDecimal expected, final BigDecimal actual, final String message) {
        if (expected == null || actual == null || expected.compareTo(actual) != 0) {
            throw new AssertionError(String.format("%s: failure; expected %s but was %s", message, expected, actual));
        }
    }

    // ---------- VARIANT: doubles ----------
    // Never assert exact equality on doubles; use a tolerance.
    private static void assertDoubleEquals(final double expected, final double actual, final String message) {
        if (Math.abs(expected - actual) > 1e-9) {
            throw new AssertionError(String.format("%s: failure; expected %s but was %s", message, expected, actual));
        }
    }

    // ---------- VARIANT: expected exception ----------
    // Pass if the expected exception is thrown; fail if nothing is thrown
    // or a different exception is thrown.
    private static void assertThrows(final Class<? extends Throwable> expectedType, final Runnable call, final String message) {
        try {
            call.run();
        } catch (Throwable e) {
            if (expectedType.isInstance(e)) {
                return; // pass
            }
            throw new AssertionError(String.format("%s: failure; expected %s but threw %s",
                    message, expectedType.getSimpleName(), e.getClass().getSimpleName()));
        }
        throw new AssertionError(String.format("%s: failure; expected %s but nothing was thrown",
                message, expectedType.getSimpleName()));
    }

    // ---------- Record practice ----------
    // A record gets equals/hashCode/toString generated from its components,
    // so the generic assertEquals above just works on records.
    // Accessors are x() / y() — no get prefix. You may add your own methods.
    record Point(int x, int y) {

        // helper method
        int manhattanDistance(final Point other) {
            return Math.abs(x - other.x) + Math.abs(y - other.y);
        }

        // static factory
        static Point origin() {
            return new Point(0, 0);
        }
    }

    private static void testRecord(final String message) {
        final Point a = new Point(1, 2);
        final Point b = new Point(1, 2);
        assertEquals(a, b, message); // passes via the record's generated equals
        assertEquals(3, a.manhattanDistance(Point.origin()), message + " (distance)");
    }
}
