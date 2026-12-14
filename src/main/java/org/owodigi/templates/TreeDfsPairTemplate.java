package org.owodigi.templates;

/**
 * Tree DFS returning a pair - the "two questions at every node" template.
 *
 * Use when the decision at a node depends on what you decided at its
 * children (or the children depend on the parent). Each call returns
 * BOTH answers for its subtree, so the parent never has to recompute.
 *
 * The two questions (House Robber III wording):
 *   1. rob  - best total from this subtree if I ROB this node
 *             (children are then blocked: use their skip values)
 *   2. skip - best total from this subtree if I SKIP this node
 *             (children are free: use the better of their two values)
 *
 * Skeleton - four moves:
 *   1. Base case: null node returns the empty pair.
 *   2. Recurse into left and right, get their pairs.
 *   3. Combine: rob  = node.val + left.skip + right.skip
 *               skip = max(left) + max(right)
 *   4. Return the pair. At the root, answer = max of the pair.
 *
 * Complexity: O(n) time (each node visited once), O(h) stack space.
 */
public class TreeDfsPairTemplate {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(final int val) {
            this.val = val;
        }
    }

    /** The pair: two answers for one subtree. Record = immutable value. */
    public record Pair(int rob, int skip) {
        int best() {
            return Math.max(rob, skip);
        }
    }

    public static int rob(final TreeNode root) {
        return dfs(root).best();
    }

    private static Pair dfs(final TreeNode node) {
        // 1. Base case
        if (node == null) {
            return new Pair(0, 0);
        }
        // 2. Recurse
        final Pair left = dfs(node.left);
        final Pair right = dfs(node.right);
        // 3. Combine - the two questions
        final int rob = node.val + left.skip() + right.skip();
        final int skip = left.best() + right.best();
        // 4. Return both answers up
        return new Pair(rob, skip);
    }
}
