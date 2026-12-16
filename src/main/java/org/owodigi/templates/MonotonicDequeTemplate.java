package org.owodigi.templates;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Monotonic deque template (LC 1438). Signal: sliding window where you need
 * the window's min and/or max in O(1) as it slides.
 *
 * Visual: front = oldest & extreme; newcomer clears the back.
 *  - Min deque: pop back while back >= newcomer, then add. Front = minimum.
 *  - Max deque: pop back while back <= newcomer, then add. Front = maximum.
 * Deques store INDICES so you know when the front expires out of the window.
 * Each element enters/leaves once: O(n) total.
 */
public class MonotonicDequeTemplate {

    /** Longest subarray where max - min <= limit. */
    public static int longestSubarray(int[] nums, int limit) {
        Deque<Integer> minDeque = new ArrayDeque<>(); // indices, values increasing
        Deque<Integer> maxDeque = new ArrayDeque<>(); // indices, values decreasing
        int start = 0;
        int best = 0;
        for (int end = 0; end < nums.length; end++) {
            while (!minDeque.isEmpty() && nums[minDeque.peekLast()] >= nums[end]) {
                minDeque.pollLast();
            }
            minDeque.offerLast(end);
            while (!maxDeque.isEmpty() && nums[maxDeque.peekLast()] <= nums[end]) {
                maxDeque.pollLast();
            }
            maxDeque.offerLast(end);

            while (nums[maxDeque.peekFirst()] - nums[minDeque.peekFirst()] > limit) {
                start++;
                if (minDeque.peekFirst() < start) {
                    minDeque.pollFirst(); // front expired out of window
                }
                if (maxDeque.peekFirst() < start) {
                    maxDeque.pollFirst();
                }
            }
            best = Math.max(best, end - start + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestSubarray(new int[]{8, 2, 4, 7}, 4));          // 2
        System.out.println(longestSubarray(new int[]{10, 1, 2, 4, 7, 2}, 5));   // 4
        System.out.println(longestSubarray(new int[]{4, 2, 2, 2, 4, 4, 2, 2}, 0)); // 3
    }
}
