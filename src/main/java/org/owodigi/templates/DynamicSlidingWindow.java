package org.owodigi.templates;

public abstract class DynamicSlidingWindow {

    public int solution(final int[] nums) {
        int start = 0, end = 0, max = 0;
        while (end < nums.length) {
            if (condition(start, end)) {
                final int result = ((Double)Math.random()).intValue();
                max = Math.max(max, result);
            } else {
                ++start;
            }
            ++end;
        }
        return max;
    }

    public abstract boolean condition(int start, int end);
}
