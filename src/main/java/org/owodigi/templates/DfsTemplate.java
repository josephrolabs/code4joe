package org.owodigi.templates;

import java.util.List;

/**
 * DFS (depth-first search) template - connected components.
 *
 * The three moves, always in this order:
 *   1. Mark visited the moment you arrive (prevents infinite recursion).
 *   2. Scan the neighbors of the current node.
 *   3. Recurse into each neighbor that is connected and not yet visited.
 *
 * Driver pattern: loop over all nodes; every time you find an unvisited
 * node, that is a new component - count it and DFS to flood-fill it.
 * Number of DFS starts = number of connected components.
 *
 * Two variants below: adjacency matrix (LC 547 Number of Provinces) and
 * adjacency list (most other graph problems). Same skeleton either way;
 * only the neighbor scan changes.
 */
public class DfsTemplate {

    // ---------- Variant 1: adjacency matrix ----------
    // graph[i][j] == 1 means i and j are connected. Time O(n^2), space O(n).

    public static int countComponentsMatrix(final int[][] graph) {
        final boolean[] visited = new boolean[graph.length];
        int components = 0;
        for (int node = 0; node < graph.length; node++) {
            if (!visited[node]) {
                components++;
                dfsMatrix(graph, visited, node);
            }
        }
        return components;
    }

    private static void dfsMatrix(final int[][] graph, final boolean[] visited, final int node) {
        visited[node] = true;                                   // 1. mark
        for (int neighbor = 0; neighbor < graph.length; neighbor++) {
            if (graph[node][neighbor] == 1 && !visited[neighbor]) {  // 2. scan
                dfsMatrix(graph, visited, neighbor);            // 3. recurse
            }
        }
    }

    // ---------- Variant 2: adjacency list ----------
    // graph.get(i) is the list of i's neighbors. Time O(V + E), space O(V).

    public static int countComponentsList(final List<List<Integer>> graph) {
        final boolean[] visited = new boolean[graph.size()];
        int components = 0;
        for (int node = 0; node < graph.size(); node++) {
            if (!visited[node]) {
                components++;
                dfsList(graph, visited, node);
            }
        }
        return components;
    }

    private static void dfsList(final List<List<Integer>> graph, final boolean[] visited, final int node) {
        visited[node] = true;                                   // 1. mark
        for (final int neighbor : graph.get(node)) {            // 2. scan
            if (!visited[neighbor]) {
                dfsList(graph, visited, neighbor);              // 3. recurse
            }
        }
    }

    public static void main(final String[] args) {
        final int[][] matrix = {
                {1, 1, 0},
                {1, 1, 0},
                {0, 0, 1}
        };
        System.out.println("matrix components: " + countComponentsMatrix(matrix)); // 2

        final List<List<Integer>> list = List.of(
                List.of(1),
                List.of(0),
                List.of()
        );
        System.out.println("list components: " + countComponentsList(list)); // 2
    }
}
