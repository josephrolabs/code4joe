package org.owodigi.templates;

/**
 * Union-Find (disjoint set) template.
 *
 * Use when the question is about CONNECTED GROUPS that merge over time:
 * provinces, accounts merging, redundant connections, earliest moment
 * everyone is connected. DFS/BFS answer "what is connected now";
 * Union-Find answers it while edges keep arriving.
 *
 * The idea: every node points to a parent; the root of the tree is the
 * group's representative. Two nodes are in the same group iff they have
 * the same root.
 *
 * The skeleton - three moves:
 *   1. parent[i] = i for all i (everyone starts in their own group).
 *   2. find(x): follow parents to the root, compressing the path so
 *      next time is one hop.
 *   3. union(a, b): find both roots; if different, attach one under
 *      the other and decrement the group count. If SAME root, a and b
 *      were already connected - that edge is redundant / forms a cycle.
 *
 * Complexity: near O(1) per operation with path compression
 * (inverse Ackermann), O(n) space.
 */
public class UnionFindTemplate {

    public static class UnionFind {
        private final int[] parent;
        private int groups;

        public UnionFind(final int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
            groups = n;
        }

        public int find(final int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // path compression
            }
            return parent[x];
        }

        /** Returns false if a and b were already in the same group. */
        public boolean union(final int a, final int b) {
            final int rootA = find(a);
            final int rootB = find(b);
            if (rootA == rootB) {
                return false;
            }
            parent[rootA] = rootB;
            groups--;
            return true;
        }

        public int groups() {
            return groups;
        }
    }
}
