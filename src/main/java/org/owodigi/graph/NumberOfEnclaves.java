package org.owodigi.graph;

/**
 * LeetCode 1020 — Number of Enclaves
 *
 * You are given an m x n binary matrix grid, where 0 represents a sea cell
 * and 1 represents a land cell.
 *
 * A move consists of walking from one land cell to another adjacent
 * (4-directionally) land cell or walking off the boundary of the grid.
 *
 * Return the number of land cells in grid for which we cannot walk off
 * the boundary of the grid in any number of moves.
 *
 * Baseline budget: 20 minutes. Volume rule: if stuck past ~15 minutes,
 * review the solution, move on, revisit later.
 *
 * Checklist:
 * 1. Read prompt
 * 2. Clarifying questions
 * 3. Work examples
 * 4. High-level approach + identify template
 * 5. Time/space complexity
 * 6. Test harness from examples
 * 7. Code with template and test
 * 8. Further exploration
 */
public class NumberOfEnclaves {

    public int numEnclaves(int[][] grid) {
        // TODO: implement
        return -1;
    }

    public static void main(String[] args) {
        NumberOfEnclaves s = new NumberOfEnclaves();

        check(s, new int[][]{
                {0, 0, 0, 0},
                {1, 0, 1, 0},
                {0, 1, 1, 0},
                {0, 0, 0, 0}}, 3);

        check(s, new int[][]{
                {0, 1, 1, 0},
                {0, 0, 1, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 0}}, 0);

        check(s, new int[][]{
                {1, 1},
                {1, 1}}, 0);

        check(s, new int[][]{
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0}}, 1);
    }

    private static void check(NumberOfEnclaves s, int[][] grid, int expected) {
        int actual = s.numEnclaves(grid);
        System.out.println((actual == expected ? "PASS" : "FAIL")
                + " expected=" + expected + " actual=" + actual);
    }
}
