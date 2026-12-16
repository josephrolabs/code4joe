package org.owodigi.templates;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Heap template. Signal: "k-th largest/smallest", "top k", "minimum rooms",
 * "merge k sorted", anything where you repeatedly need the current extreme.
 *
 * Java: PriorityQueue is a MIN-heap by default. For max-heap:
 *   new PriorityQueue<>(Comparator.reverseOrder())
 * or PriorityQueue<Integer>((a, b) -> b - a)  (careful: overflow; prefer comparing)
 *
 * Moves: offer (add), poll (remove extreme), peek (look at extreme). All O(log n).
 */
public class HeapTemplate {

    /** Meeting Rooms II: sort by start, min-heap of end times. Heap size = rooms. */
    public static int minMeetingRooms(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> endTimes = new PriorityQueue<>();
        for (int[] interval : intervals) {
            // Earliest-ending meeting done before this one starts? Reuse its room.
            if (!endTimes.isEmpty() && endTimes.peek() <= interval[0]) {
                endTimes.poll();
            }
            endTimes.offer(interval[1]);
        }
        return endTimes.size();
    }

    /** K-th largest: keep a min-heap of size k; its top is the answer. */
    public static int kthLargest(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int num : nums) {
            heap.offer(num);
            if (heap.size() > k) {
                heap.poll(); // evict smallest; only k largest survive
            }
        }
        return heap.peek();
    }

    public static void main(String[] args) {
        System.out.println(minMeetingRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}})); // 2
        System.out.println(kthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));               // 5
    }
}
