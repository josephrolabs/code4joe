package org.owodigi.array;

/**
 * Problem — Longest Continuous Subarray With Absolute Diff ≤ Limit (LeetCode 1438)
 * Given an integer array nums and an integer limit, return the length of the longest subarray such that the absolute difference between any two elements in the subarray is less than or equal to limit.
 * Examples:
 * nums = [8,2,4,7], limit = 4 → 2
 * nums = [10,1,2,4,7,2], limit = 5 → 4
 * nums = [4,2,2,2,4,4,2,2], limit = 0 → 3
 * Constraints: 1 ≤ nums.length ≤ 10^5, 1 ≤ nums[i] ≤ 10^9, 0 ≤ limit ≤ 10^9
 *
 * Work:
 * Clarifying questions,
 * Will we ever have empty arrays or negative limits>
 * Is there always an answer (will there always be length > 0)?
 * How large can the number of elements in the array get?
 * What should I return? ( length or subarray)?
 * Duplicates allowed?
 *
 * Approach -
 * keep a running global max of the longest subarray seen
 * have a start variable for starting element, end variable
 * keep a local min and max of elements seen,
 * calculate the difference of the new element to the min and max and expand until the limit is exceeded
 * when exceeded, store the max value if it is the max and start a new start and end at the current element
 */
public class LongestContinuousSubarray {

    public static int length(final int[] nums, final int limit) {
        int start = 0, end = 0, maxLength = 0, minValue = Integer.MAX_VALUE, maxValue = Integer.MIN_VALUE;
        while (end < nums.length) {
            final int value = nums[end];
            minValue = Math.min(minValue, value);
            maxValue = Math.max(maxValue, value);
            if (Math.abs(value - minValue) <= limit && Math.abs(value - maxValue) <= limit) {
                final int length = end - start + 1;
                maxLength = Math.max(maxLength, length);
            } else {
                ++start;
                minValue = Integer.MAX_VALUE;
                maxValue = Integer.MIN_VALUE;
            }
            ++end;
        }
        return maxLength;
    }

    public static void main(String[] args) {
        test(2, new int[]{8,2,4,7}, 4, "test 1");
        test(4, new int[]{10,1,2,4,7,2}, 5, "test 2");
        test(3, new int[]{4,2,2,2,4,4,2,2}, 0, "test 3");
        System.out.println("All tests passed.");
    }

    public static void test(final int expected, final int[] nums, final int limit, final String message) {
        final Integer actual = LongestContinuousSubarray.length(nums, limit);
        assertEquals(expected, actual, message);
    }

    private static void assertEquals(final Integer expected, final Integer actual, final String message) {
        if (actual.compareTo(expected) != 0) {
            throw new AssertionError(message + ": failure; expected " + expected + " but was " + actual + ".");
        }
    }
}
