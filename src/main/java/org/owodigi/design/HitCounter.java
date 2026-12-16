package org.owodigi.design;

/**
 * Design a HitCounter that counts hits in the past 5 minutes (300 seconds).
 *
 * Methods:
 *   void hit(int timestamp)     - record a hit at the given timestamp (seconds)
 *   int getHits(int timestamp)  - hits in (timestamp - 300, timestamp]
 *
 * Timestamps are in seconds. Calls come in chronological order.
 * Multiple hits may share the same timestamp.
 *
 * Example:
 *   hit(1); hit(2); hit(3);
 *   getHits(4)   -> 3
 *   hit(300);
 *   getHits(300) -> 4
 *   getHits(301) -> 3   // hit at t=1 has aged out
 */
public class HitCounter {

    public HitCounter() {
    }

    public void hit(int timestamp) {
    }

    public int getHits(int timestamp) {
        return 0;
    }

    public static void main(String[] args) {
        HitCounter counter = new HitCounter();
        counter.hit(1);
        counter.hit(2);
        counter.hit(3);
        assertEquals("getHits(4)", 3, counter.getHits(4));
        counter.hit(300);
        assertEquals("getHits(300)", 4, counter.getHits(300));
        assertEquals("getHits(301)", 3, counter.getHits(301));
        System.out.println("ALL TESTS PASSED");
    }

    private static void assertEquals(String testName, Object expected, Object actual) {
        if (!java.util.Objects.equals(expected, actual)) {
            throw new AssertionError(testName + ": expected " + expected + " but was " + actual);
        }
    }
}
