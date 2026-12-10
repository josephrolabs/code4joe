package org.owodigi.templates;

import java.util.HashSet;
import java.util.Set;

public class ArrayDFS {

    public static void visitNeighbors(final int node, final Set<Integer> visited, final int[][] graph) {
        visited.add(node);
        for (int neighbor = 0; neighbor < graph.length;  ++neighbor) {
            if (graph[node][neighbor] == 1 && !visited.contains(neighbor)) {
                visitNeighbors(neighbor, visited, graph);
            }
        }
    }

    public static int visitAllNodes(final int[][] graph) {
        final Set<Integer> visited = new HashSet<>();
        int connectedGroupCount = 0;
        for (int node = 0; node < graph.length; ++node) {
            if(!visited.contains(node)) {
                ++connectedGroupCount;
                visitNeighbors(node, visited, graph);
            }
        }
        return connectedGroupCount;
    }

}
