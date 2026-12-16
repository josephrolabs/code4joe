package org.owodigi.templates;

/**
 * Two pointers template. Signal: SORTED array + pair/triple with a target,
 * palindrome check, in-place dedupe/removal, container-with-most-water.
 * If the array isn't sorted and sorting doesn't break the problem, sort first.
 *
 * Moves: left at start, right at end; compare; move the pointer that can
 * improve the answer. Each pointer moves at most n times: O(n).
 */
public class TwoPointersTemplate {

    /** Sorted array: does a pair sum to target? */
    public static boolean twoSumSorted(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int sum = nums[left] + nums[right];
            if (sum == target) {
                return true;
            } else if (sum < target) {
                left++;   // need a bigger sum
            } else {
                right--;  // need a smaller sum
            }
        }
        return false;
    }

    /** Same-direction variant: remove duplicates in place, return new length. */
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int write = 1;
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[read - 1]) {
                nums[write++] = nums[read];
            }
        }
        return write;
    }

    public static void main(String[] args) {
        System.out.println(twoSumSorted(new int[]{2, 7, 11, 15}, 9)); // true
        System.out.println(removeDuplicates(new int[]{1, 1, 2, 3, 3})); // 3
    }
}
