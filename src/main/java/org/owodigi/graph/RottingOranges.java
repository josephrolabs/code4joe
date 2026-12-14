package org.owodigi.graph;

import java.util.Objects;

/**
 * LeetCode 994 - Rotting Oranges
 * https://leetcode.com/problems/rotting-oranges/
 *
 * You are given an m x n grid where each cell can have one of three values:
 *   0 representing an empty cell,
 *   1 representing a fresh orange, or
 *   2 representing a rotten orange.
 *
 * Every minute, any fresh orange that is 4-directionally adjacent to a
 * rotten orange becomes rotten.
 *
 * Return the minimum number of minutes that must elapse until no cell has
 * a fresh orange. If this is impossible, return -1.
 *
 * Constraints:
 *   m == grid.length, n == grid[i].length
 *   1 <= m, n <= 10
 *   grid[i][j] is 0, 1, or 2.
 *
 * Baseline budget: 20 minutes. Volume rule: if stuck past ~15 minutes,
 * review the solution, move on, revisit later.
 */
public class RottingOranges {

    public static int orangesRotting(final int[][] grid) {
        // TODO: implement
        return -2;
    }

    public static void main(final String[] args) {
        test(4, new int[][]{
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}}, "example1");
        test(-1, new int[][]{
                {2, 1, 1},
                {0, 1, 1},
                {1, 0, 1}}, "example2Impossible");
        test(0, new int[][]{
                {0, 2}}, "example3NoFresh");
        test(2, new int[][]{
                {2, 1, 1, 1}}, "singleRow");
        System.out.println("ALL TESTS PASSED");
    }

    private static void test(final int expected, final int[][] grid, final String message) {
        final int actual = orangesRotting(grid);
        assertEquals(expected, actual, message);
    }

    private static void assertEquals(final Object expected, final Object actual, final String message) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(String.format("%s: failure; expected %s but was %s", message, expected, actual));
        }
    }
}
