package org.owodigi.templates;

/**
 * Binary search template. Signal: SORTED input, or "minimum X such that
 * condition holds" where the condition is monotonic (false...false true...true).
 * O(log n). The overflow-safe midpoint: left + (right - left) / 2.
 */
public class BinarySearchTemplate {

    /** Classic: index of target in sorted array, or -1. */
    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    /**
     * Answer-space variant (the one interviews love): smallest speed/capacity
     * such that feasible(x) is true. feasible must be monotonic.
     * Example shape: Koko eating bananas, ship packages in D days.
     */
    public static int minFeasible(int low, int high, java.util.function.IntPredicate feasible) {
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (feasible.test(mid)) {
                high = mid;       // mid works; maybe smaller works too
            } else {
                low = mid + 1;    // mid too small
            }
        }
        return low;
    }

    public static void main(String[] args) {
        System.out.println(search(new int[]{-1, 0, 3, 5, 9, 12}, 9)); // 4
        // smallest x with x*x >= 50 -> 8
        System.out.println(minFeasible(1, 50, x -> x * x >= 50));     // 8
    }
}
