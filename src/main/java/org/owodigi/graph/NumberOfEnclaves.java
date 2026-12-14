package org.owodigi.graph;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * LeetCode 1020 — Number of Enclaves.
 *
 * Count land cells that cannot reach the grid boundary by moving
 * 4-directionally through other land cells.
 */
public class NumberOfEnclaves {
    public record Cell(int row, int column) {
        public static Cell of(final int row, final int column) {
            return new Cell(row, column);
        }
    }

    /**
     * Iteratively visits every land cell connected to the starting cell.
     * Cells are marked visited when pushed, preventing duplicate work.
     */
    private static int walkLand(
            final Cell start,
            final Set<Cell> visited,
            final int[][] grid) {

        final ArrayDeque<Cell> stack = new ArrayDeque<>();
        stack.push(start);
        visited.add(start);

        int landCount = 0;

        while (!stack.isEmpty()) {
            final Cell cell = stack.pop();
            landCount++;

            final Cell[] neighbors = {
                Cell.of(cell.row - 1, cell.column),
                Cell.of(cell.row + 1, cell.column),
                Cell.of(cell.row, cell.column - 1),
                Cell.of(cell.row, cell.column + 1)
            };

            for (final Cell neighbor : neighbors) {
                if (canWalk(neighbor, visited, grid)) {
                    visited.add(neighbor);
                    stack.push(neighbor);
                }
            }
        }

        return landCount;
    }

    private static int visitBlock(
            final int startRow,
            final int endRow,
            final int startColumn,
            final int endColumn,
            final Set<Cell> visited,
            final int[][] grid) {

        int landCount = 0;

        for (int row = startRow; row <= endRow; ++row) {
            for (int column = startColumn; column <= endColumn; ++column) {
                final Cell cell = Cell.of(row, column);
                if (canWalk(cell, visited, grid)) {
                    landCount += walkLand(cell, visited, grid);
                }
            }
        }

        return landCount;
    }

    private static boolean canWalk(
            final Cell cell,
            final Set<Cell> visited,
            final int[][] grid) {

        return inBounds(cell, grid)
                && !visited.contains(cell)
                && isLand(cell, grid);
    }

    private static boolean inBounds(final Cell cell, final int[][] grid) {
        return cell.row >= 0
                && cell.row < grid.length
                && cell.column >= 0
                && cell.column < grid[0].length;
    }

    private static boolean isLand(final Cell cell, final int[][] grid) {
        return grid[cell.row][cell.column] == 1;
    }

    public static int numEnclaves(final int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0] == null
                || grid[0].length == 0) {
            return 0;
        }

        final int rows = grid.length;
        final int columns = grid[0].length;
        final Set<Cell> visited = new HashSet<>();

        // Visit land connected to each of the four boundaries.
        visitBlock(0, 0, 0, columns - 1, visited, grid);
        visitBlock(rows - 1, rows - 1, 0, columns - 1, visited, grid);
        visitBlock(0, rows - 1, 0, 0, visited, grid);
        visitBlock(0, rows - 1, columns - 1, columns - 1, visited, grid);

        // Any land not reached from a boundary is an enclave.
        return visitBlock(1, rows - 2, 1, columns - 2, visited, grid);
    }

    public static void main(String[] args) {
        test(3, new int[][]{
                {0, 0, 0, 0},
                {1, 0, 1, 0},
                {0, 1, 1, 0},
                {0, 0, 0, 0}}, "test 1: enclosed component");

        test(0, new int[][]{
                {0, 1, 1, 0},
                {0, 0, 1, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 0}}, "test 2: boundary-connected component");

        test(0, new int[][]{
                {1, 1},
                {1, 1}}, "test 3: all boundary");

        test(1, new int[][]{
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0}}, "test 4: single enclave");

        test(2, new int[][]{
                {0, 0, 0, 0, 0},
                {0, 1, 1, 0, 1},
                {0, 0, 0, 0, 0}}, "test 5: wide rectangular grid");

        test(3, new int[][]{
                {0, 0, 0},
                {0, 1, 0},
                {0, 1, 0},
                {0, 1, 0},
                {0, 0, 0}}, "test 6: tall rectangular grid");

        test(0, new int[][]{
                {1, 0, 1, 1, 0}}, "test 7: single row");

        test(0, new int[][]{
                {1},
                {0},
                {1}}, "test 8: single column");

        test(0, new int[][]{}, "test 9: empty grid");
    }

    private static void test(
            final int expected,
            final int[][] grid,
            final String message) {

        final int actual = numEnclaves(grid);
        assertEquals(expected, actual, message);
    }

    private static void assertEquals(
            final Object expected,
            final Object actual,
            final String message) {

        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(String.format(
                    "%s: failure; expected %s but was %s",
                    message, expected, actual));
        }
    }
}
