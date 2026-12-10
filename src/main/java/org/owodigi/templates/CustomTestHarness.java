package org.owodigi.templates;

import java.util.Objects;

/**
 * Notes:
 *  - Works with records (If version supports it, use this to save time; otherwise, write custom assertEquals()
 *  - With BigDecimal, use compareTo rather than equals ("1.0" != "1.00")
 *  - Careful with double arithmetic, i.e. 0.2d + 0.3d != 0.5d
 */
public class CustomTestHarness {

    public static int solution() {
        return Integer.MAX_VALUE;
    }

    public static void main(String[] args) {
        test(1, "test 1");
        test(2, "test 2");
        System.out.println("All tests passed.");
    }

    private static void test(final int expected, final String message) {
        final int actual = solution();
        assertEquals(expected, actual, message);
    }

    private static void assertEquals(final Object expected, final Object actual, final String message) {
        if(!Objects.equals(expected, actual)) {
            throw new AssertionError(String.format("%s: failure; expected %s but was %s", message, expected, actual));
        }
    }
}
