package org.owodigi.graph;

import java.util.*;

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
    public enum State {Empty, Fresh, Rotten};
    public record Cell(int row, int column) {
        public static Cell of(final int row, final int column) {
            return new Cell(row, column);
        }
        public Cell above() {return Cell.of(row - 1, column);}
        public Cell below() {return Cell.of(row + 1, column);}
        public Cell left() {return Cell.of(row, column - 1);}
        public Cell right() {return Cell.of(row, column + 1);}
    }
    public record Grid(int[][] grid) {
        public boolean inBounds(final Cell cell) {
            return (cell.row() >= 0 && cell.row() < grid.length) &&
                    (cell.column() >= 0 && cell.column < grid[0].length);
        }

        private boolean freshOrangesExist() {
            for (int row = 0; row < grid.length; ++row) {
                for (int column = 0; column < grid[0].length; ++column) {
                    final Cell cell = Cell.of(row, column);
                    if (state(cell) == State.Fresh) {
                        return true;
                    }
                }
            }
            return false;
        }

        private State state(final Cell cell) {
            final int value = grid[cell.row()][cell.column()];
            return switch (value) {
                case 0 -> State.Empty;
                case 1 -> State.Fresh;
                case 2 -> State.Rotten;
                default -> throw new IllegalStateException("Invalid state %s".formatted(value));
            };
        }

        public boolean rot(final Collection<Cell> cells) {
            boolean rot = false;
            for (final Cell cell : cells) {
                grid[cell.row()][cell.column()] = 2;
                rot = true;
            }
            return rot;
        }

        public Collection<Cell> rottenCells() {
            final Set<Cell> rottenOranges = new HashSet<>();
            for (int row = 0; row < grid.length; ++row) {
                for (int column = 0; column < grid[0].length; ++column) {
                    final Cell cell = Cell.of(row, column);
                    if (state(cell) == State.Rotten) {
                        rottenOranges.add(cell);
                    }
                }
            }
            return rottenOranges;
        }

        private void add(final Cell cell, final Collection<Cell> cells) {
            cells.add(cell);
        }

        public Collection<Cell> adjacentCells(final Cell cell) {
            final Set<Cell> adjacentCells = new HashSet<>();
            add(cell.above(), adjacentCells);
            add(cell.below(), adjacentCells);
            add(cell.left(), adjacentCells);
            add(cell.right(), adjacentCells);
            return adjacentCells;
        }
    }


    public static int orangesRotting(final int[][] cells) {
        final Grid grid = new Grid(cells);
        final Queue<Cell> toVisit = new ArrayDeque<>(grid.rottenCells());
        int minutes = 0;
        while (!toVisit.isEmpty()) {
            final int levelSize = toVisit.size();
            boolean orangesRotted = false;
            for (int i = 0; i < levelSize; ++i) {
                final Cell cell = toVisit.poll();
                final Collection<Cell> adjacentCells = grid.adjacentCells(cell);
                adjacentCells.removeIf(adjacentCell -> !grid.inBounds(adjacentCell));
                adjacentCells.removeIf(adjacentCell -> grid.state(adjacentCell)  != State.Fresh);
                if(grid.rot(adjacentCells)) {
                    orangesRotted = true;
                }
                toVisit.addAll(adjacentCells);
            }
            if (orangesRotted) {
                ++minutes;
            }
        }
        return grid.freshOrangesExist() ? -1 : minutes;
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
