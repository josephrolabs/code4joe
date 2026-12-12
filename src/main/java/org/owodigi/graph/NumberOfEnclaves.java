package org.owodigi.graph;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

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
    public record Cell(int row, int column) {
        public static Cell of(final int row, final int column) {
            return new Cell(row, column);
        }
    }

    private static int visitConnectedLandCells(final Cell cell, final Set<Cell> visited, final int[][] grid) {
        visited.add(cell);
        int landCount = 1;
        final Cell above = Cell.of(cell.row - 1, cell.column);
        final Cell below = Cell.of(cell.row + 1, cell.column);
        final Cell left = Cell.of(cell.row, cell.column - 1);
        final Cell right = Cell.of(cell.row, cell.column + 1);
        if (isVisitableLand(above, visited, grid)) {
            landCount += visitConnectedLandCells(above,visited, grid);
        }


        return landCount;
    }

    private static int visitBlock(final int startRow, final int endRow, final int startColumn, final int endColumn, final Set<Cell> visited, final int[][] grid) {
        for (int row = startRow; row <= endRow; ++row) {
            for (int column = startColumn; column <= endColumn; ++column) {
                final Cell cell = Cell.of(row, column);
                if (!visited.contains(cell) && isLand(cell, grid)) {
                    visitConnectedLandCells(cell, visited, grid);
                }
            }
        }
    }

    private static boolean isVisitableLand(final Cell cell, final Set<Cell> visited, final int[][] grid) {
        return inBounds(cell, grid) && !visited.contains(cell) && isLand(cell, grid);
    }

    private static boolean inBounds(final Cell cell, final int[][] grid) {
        return (cell.row >= 0 && cell.row < grid.length) && (cell.column >= 0 && cell.column < grid.length);
    }

    public static boolean isLand(final Cell cell, final int[][] grid) {
        return grid[cell.row][cell.column] == 1;
    }

    public static int numEnclaves(final int[][] grid) {
        final Set<Cell> visited = new HashSet<>();
        visitRow(0, 0, grid.length - 1, visited, grid);
        visitRow(grid.length - 1, 0, grid.length - 1, visited, grid);
        visitColumn(0, 0, grid.length - 1, visited, grid);
        visitColumn(grid.length - 1, 0, grid.length - 1, visited, grid);
        int enclaveCount = 0;
        // visit the all the remaining land cells and count
        for (int row = 1; row < grid.length - 2; ++row) {
            enclaveCount += visitRow(row, 1, grid.length - 2, visited, grid);
        }
        return enclaveCount;
    }

    public static void main(String[] args) {
        test(1, new int[][]{
                {0, 0, 0, 0},
                {1, 0, 1, 0},
                {0, 1, 1, 0},
                {0, 0, 0, 0}}, "test 1");
        test(1, new int[][]{
                {0, 1, 1, 0},
                {0, 0, 1, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 0}}, "test 2");
        test(0, new int[][]{
                {1, 1},
                {1, 1}}, "test 3");
        test(1, new int[][]{
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0}}, "test 4");
    }

    private static void test(final int expected, final int[][] grid, final String message) {
        final int actual = numEnclaves(grid);
        assertEquals(expected, actual, message);
    }

    private static void assertEquals(final Object expected, final Object actual, final String message) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(String.format("%s: failure; expected %s but was %s", message, expected, actual));
        }
    }
}
