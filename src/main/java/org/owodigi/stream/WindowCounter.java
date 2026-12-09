package org.owodigi.stream;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * Time-Window Counter
 *
 * Design a class that records numbers as they arrive and can answer counts over a sliding 5-minute (300 second) window.
 *
 * Example:
 * put(7, 1000)
 * put(8, 1010)
 * put(7, 1020)
 * count(7, 1030)     -> 2
 * countAll(1030)     -> 3
 * countAll(1319)     -> 1   // only the t=1020 put is still in the window
 * count(7, 1320)     -> 0   // t=1020 is exactly on the edge, and the window excludes it
 *
 * Work:
 *
 * 1. Clarifying questions as comments —
 *
 * think about: do timestamps always arrive in increasing order? What happens to old data? How often is each method called?
 * Approach + Big-O out loud before coding — for all three methods
 * Code it
 * Test with the example — especially the two boundary cases at the end, they're where this problem is won or lost
 */
public class WindowCounter {
    private final LinkedHashMap<Long, Map<Integer, Integer>> timestampToCount = new LinkedHashMap<>();

    public void put(final int number, final long timestampSeconds) {
        final Map<Integer, Integer> counts;
        if (timestampToCount.containsKey(timestampSeconds)) {
            counts = timestampToCount.get(timestampSeconds);
            final Integer count = counts.getOrDefault(number, 0);
            counts.put(number, count + 1);
        } else {
            counts = new HashMap<>();
            counts.put(number, 1);
            timestampToCount.put(timestampSeconds, counts);
        }
        if (!timestampToCount.isEmpty()) {
            final long start = timestampToCount.firstEntry().getKey();
            final long end = timestampToCount.lastEntry().getKey();
            if (end - start >= 300) {
                deleteBeforeInclusive(timestampSeconds, timestampToCount);
            }
        }
    }

    private void deleteBeforeInclusive(
            final long timestampSeconds,
            final LinkedHashMap<Long, Map<Integer, Integer>> timestampToCount) {
        timestampToCount.entrySet().removeIf(entry -> entry.getKey() <= timestampToCount.lastEntry().getKey() - 300);
    }

    /**
     * how many times number was put in (now - 300, now]
     * @param number
     * @param nowSeconds
     * @return
     */
    public int count(int number, long nowSeconds) {
        return timestampToCount
            .entrySet()
            .stream()
            .filter(entry -> entry.getKey() > nowSeconds - 300)
            .filter(entry -> entry.getKey() <= nowSeconds)
            .filter(entry -> entry.getValue().containsKey(number))
            .mapToInt(frequencies -> frequencies.getValue().get(number))
            .sum();
    }

    /**
     * total puts of any number in (now - 300, now]
     *
     * @param nowSeconds
     * @return
     */
    public int countAll(long nowSeconds) {
        return timestampToCount
                .entrySet()
                .stream()
                .filter(entry -> entry.getKey() > nowSeconds - 300)
                .filter(entry -> entry.getKey() <= nowSeconds)
                .mapToInt(frequencies -> frequencies.getValue().values().stream().mapToInt(Integer::intValue).sum())
                .sum();
    }

    /**
     *  * put(7, 1000)
     *  * put(8, 1010)
     *  * put(7, 1020)
     *  * count(7, 1030)     -> 2
     *  * countAll(1030)     -> 3
     *  * countAll(1319)     -> 1   // only the t=1020 put is still in the window
     *  * count(7, 1320)     -> 0   // t=1020 is exactly on the edge, and the window excludes it
     * @param args
     */
    public static void main(final String[] args) {
        final WindowCounter counter = new WindowCounter();
        counter.put(7, 1000);
        counter.put(8, 1010);
        counter.put(7, 1020);
        testCount(2, 7, 1030, counter, "test count 1");
        testCountAll(3, 1030, counter, "test count All 1");
        testCountAll(1, 1319, counter, "test count All 2");
        testCount(0, 7, 1320, counter, "test count 2");
        System.out.println("All tests passed.");
    }

    private static void testCountAll(final int expected, final long nowSeconds, WindowCounter counter, String message) {
        final int actual = counter.countAll(nowSeconds);
        assertEquals(expected, actual, message);
    }

    private static void assertEquals(final Integer expected, final Integer actual, final String message) {
        if (actual.compareTo(expected) != 0) {
            throw new AssertionError(message + ": failure; expected " + expected + " but was " + actual + ".");
        }
    }

    private static void testCount(
            final int expected,
            final int number,
            final long nowSeconds,
            final WindowCounter counter,
            final String message) {
        final Integer actual = counter.count(number, nowSeconds);
        assertEquals(expected, actual, message);
    }
}
