package org.owodigi.templates;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Objects;

public class CustomTestHarness {
    public record Point(int x, int y) {
        // helper method
        int manhattanDistance(final Point other) {
            return Math.abs(x - other.x) + Math.abs(y - other.y);
        }

        // static factory
        static Point origin() {
            return new Point(0, 0);
        }
    }

    public static int solution() {
        return Integer.MAX_VALUE;
    }

    public static Point getPoint() {
        return Point.origin();
    }

    static class BasicHarness {
        public static void main(String[] args) {
            test(1, "test 1");
            test(2, "test 2");
            System.out.println("All tests passed.");
        }

        private static void test(final int expected, final String message) {
            final int actual = solution();
            assertEquals(expected, actual, message);
        }

        /**
         * BASIC assert: one generic version covers almost everything
         * Objects.equals is null-safe; primitives autobox (int -> Integer, etc.).
         *
         * @param expected
         * @param actual
         * @param message
         */
        private static void assertEquals(final Object expected, final Object actual, final String message) {
            if (!Objects.equals(expected, actual)) {
                throw new AssertionError(String.format("%s: failure; expected %s but was %s", message, expected, actual));
            }
        }
    }

    static class RecordVariant {
        public static void main(String[] args) {
            testPoint(Point.origin(), "testPoint");
            System.out.println("All tests passed.");
        }

        private static void testPoint(final Point expected, final String message) {
            final Point actual = getPoint();
            BasicHarness.assertEquals(expected, actual, message);
        }
    }

    static class ArrayVariant {
        /**
         * Object / nested arrays: Arrays.deepEquals (compares contents recursively).
         *
         * @param expected
         * @param actual
         * @param message
         */
        private static void assertArrayEquals(final Object[] expected, final Object[] actual, final String message) {
            if (!Arrays.deepEquals(expected, actual)) {
                throw new AssertionError(String.format("%s: failure; expected %s but was %s",
                        message, Arrays.deepToString(expected), Arrays.deepToString(actual)));
            }
        }

        /**
         * Flat primitive arrays: Arrays.equals (deepEquals will not take an int[]).
         *
         * @param expected
         * @param actual
         * @param message
         */
        private static void assertArrayEquals(final int[] expected, final int[] actual, final String message) {
            if (!Arrays.equals(expected, actual)) {
                throw new AssertionError(String.format("%s: failure; expected %s but was %s",
                        message, Arrays.toString(expected), Arrays.toString(actual)));
            }
        }
    }

    static class BigDecimalVariant {
        /**
         * BigDecimal.equals is scale-sensitive (1.0 != 1.00); compareTo compares value only.
         *
         * @param expected
         * @param actual
         * @param message
         */
        private static void assertBigDecimalEquals(final BigDecimal expected, final BigDecimal actual, final String message) {
            if (expected == null || actual == null || expected.compareTo(actual) != 0) {
                throw new AssertionError(String.format("%s: failure; expected %s but was %s", message, expected, actual));
            }
        }
    }

    /**
     * Double arithmetic is not exact and should use
     */
    static class DoubleVariant {
        private static void assertDoubleEquals(final double expected, final double actual, final String message) {
            if (Math.abs(expected - actual) > 1e-9) {
                throw new AssertionError(String.format("%s: failure; expected %s but was %s", message, expected, actual));
            }
        }
    }

    static class ExceptionVariant {

        private static void throwError(final Class<? extends Throwable> expected, final Class<? extends Throwable> actual, final String message) {
            final String actualExceptionName = actual == null ? "nothing was thrown" : actual.getClass().getSimpleName();
            throw new AssertionError(String.format("%s: failure; expected %s but threw %s",
                    message, expected.getSimpleName(), actualExceptionName));
        }

        private static void assertThrows(final int expected, final Class<? extends Throwable> expectedType, final String message) {
            try {
                BasicHarness.test(expected, message);
            } catch (Throwable e) {
                if (expectedType.isInstance(e)) {
                    return;
                }
                throwError(expectedType, e.getClass(), "Wrong Exception Throw");
            }
            throwError(expectedType, null, "Expected Exception");
        }
    }
}
