package org.owodigi.templates;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * BFS template - breadth-first search, level by level.
 *
 * Use when the question asks for the MINIMUM steps / minutes / distance,
 * or anything that spreads outward in waves (rot, infection, fire,
 * shortest path in an unweighted graph). DFS dives deep; BFS expands
 * in rings, so the first time BFS reaches a cell is the shortest way.
 *
 * The skeleton - five moves:
 *   1. Queue + visited. Mark visited when a cell ENTERS the queue,
 *      not when it leaves, or it gets queued many times.
 *   2. Seed the queue with ALL starting cells at once (multi-source).
 *      Every rotten orange is a minute-0 source.
 *   3. Level loop: snapshot queue.size() = this minute's wave.
 *      Process exactly that many cells, then minutes++.
 *   4. For each cell, check 4 neighbors: in bounds, not visited,
 *      and (for Rotting Oranges) fresh. Mark + enqueue.
 *   5. After the loop: if fresh remain, answer is -1 (unreachable);
 *      otherwise minutes.
 *
 * Complexity: O(m*n) time (each cell queued once), O(m*n) space.
 */
public class BfsTemplate {

    public record Cell(int row, int column) {
    }

    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    /** Rotting Oranges (LC 994) written from the skeleton. */
    public static int orangesRotting(final int[][] grid) {
        final int rows = grid.length;
        final int cols = grid[0].length;
        final Queue<Cell> queue = new ArrayDeque<>();
        int fresh = 0;

        // 2. Seed: every rotten orange starts in the queue; count fresh.
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < cols; column++) {
                if (grid[row][column] == 2) {
                    queue.offer(new Cell(row, column));
                } else if (grid[row][column] == 1) {
                    fresh++;
                }
            }
        }

        int minutes = 0;
        // 3. Level loop: one pass = one minute of spread.
        while (!queue.isEmpty() && fresh > 0) {
            final int waveSize = queue.size();
            for (int i = 0; i < waveSize; i++) {
                final Cell cell = queue.poll();
                // 4. Four neighbors.
                for (final int[] direction : DIRECTIONS) {
                    final int nextRow = cell.row() + direction[0];
                    final int nextColumn = cell.column() + direction[1];
                    if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= cols) {
                        continue;
                    }
                    if (grid[nextRow][nextColumn] != 1) {
                        continue; // empty or already rotten: nothing to do
                    }
                    grid[nextRow][nextColumn] = 2; // mark visited by rotting it
                    fresh--;
                    queue.offer(new Cell(nextRow, nextColumn));
                }
            }
            minutes++;
        }

        // 5. Fresh left over = unreachable.
        return fresh == 0 ? minutes : -1;
    }
}
