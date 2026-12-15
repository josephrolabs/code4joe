package org.owodigi.graph;

import java.util.Arrays;
import java.util.Objects;

/**
 * LeetCode 684 - Redundant Connection
 * https://leetcode.com/problems/redundant-connection/
 *
 * In this problem, a tree is an undirected graph that is connected and
 * has no cycles. You are given a graph that started as a tree with n
 * nodes labeled from 1 to n, with one additional edge added. The added
 * edge has two different vertices chosen from 1 to n, and was not an
 * edge that already existed. The graph is represented as an array edges
 * of length n where edges[i] = [ai, bi] indicates an edge between nodes
 * ai and bi.
 *
 * Return an edge that can be removed so that the resulting graph is a
 * tree of n nodes. If there are multiple answers, return the answer
 * that occurs last in the input.
 *
 * Constraints:
 *   n == edges.length
 *   3 <= n <= 1000
 *   edges[i].length == 2
 *   1 <= ai < bi <= edges.length
 *   ai != bi, no repeated edges.
 *
 * Baseline budget: 20 minutes. Volume rule: if stuck past ~15 minutes,
 * review the solution, move on, revisit later.
 */
public class RedundantConnection {

    public static int[] findRedundantConnection(final int[][] edges) {
        // TODO: implement
        return new int[]{-1, -1};
    }

    public static void main(final String[] args) {
        test(new int[]{2, 3}, new int[][]{{1, 2}, {1, 3}, {2, 3}}, "example1");
        test(new int[]{1, 4}, new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}, "example2");
        test(new int[]{1, 4}, new int[][]{{1, 2}, {3, 4}, {2, 3}, {1, 4}}, "twoPairsThenCycle");
        System.out.println("ALL TESTS PASSED");
    }

    private static void test(final int[] expected, final int[][] edges, final String message) {
        final int[] actual = findRedundantConnection(edges);
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(String.format("%s: failure; expected %s but was %s",
                    message, Arrays.toString(expected), Arrays.toString(actual)));
        }
    }
}
