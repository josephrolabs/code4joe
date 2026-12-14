package org.owodigi.tree;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;

/**
 * LeetCode 337 - House Robber III
 * https://leetcode.com/problems/house-robber-iii/
 *
 * The thief has found a new place for his thievery again. There is only
 * one entrance to this area, called root. Besides the root, each house
 * has one and only one parent house. After a tour, the smart thief
 * realized that all houses in this place form a binary tree. It will
 * automatically contact the police if two directly-linked houses were
 * broken into on the same night.
 *
 * Given the root of the binary tree, return the maximum amount of money
 * the thief can rob without alerting the police.
 *
 * Constraints:
 *   The number of nodes in the tree is in the range [1, 10^4].
 *   0 <= Node.val <= 10^4
 *
 * Baseline budget: 20 minutes. Volume rule: if stuck past ~15 minutes,
 * review the solution, move on, revisit later.
 *
 *  * Checklist:
 *  * 1. Read prompt
 *  * 2. Clarifying questions
 *  * 3. Work examples
 *  * 4. High-level approach + identify template
 *  * 5. Time/space complexity
 *  * 6. Test harness from examples
 *  * 7. Code with template and test
 *  * 8. Further exploration
 */
public class HouseRobberIII {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(final int val) {
            this.val = val;
        }
    }

    record Pair(int rob, int skip) {
        public int best() {
            return Math.max(rob, skip);
        }
    }



    public static int rob(final TreeNode root) {
        return dfs(root).best();
    }

    private static Pair dfs(final TreeNode node) {
        if (node == null) {
            return new Pair(0,0);
        }
        final Pair left = dfs(node.left);
        final Pair right = dfs(node.right);
        final int rob = node.val + left.skip + right.skip;
        final int skip = left.best() + right.best();
        return new Pair(rob, skip);
    }

    public static void main(final String[] args) {
        //        3
        //       / \
        //      2   3
        //       \   \
        //        3   1
        // Rob 3 + 3 + 1 = 7
        test(7, new Integer[]{3, 2, 3, null, 3, null, 1}, "example1");

        //        3
        //       / \
        //      4   5
        //     / \   \
        //    1   3   1
        // Rob 4 + 5 = 9
        test(9, new Integer[]{3, 4, 5, 1, 3, null, 1}, "example2");

        test(5, new Integer[]{5}, "singleNode");
        test(7, new Integer[]{2, 1, 3, null, 4}, "robChildren");
        System.out.println("ALL TESTS PASSED");
    }

    private static void test(final int expected, final Integer[] levelOrder, final String message) {
        final int actual = rob(buildTree(levelOrder));
        assertEquals(expected, actual, message);
    }

    private static TreeNode buildTree(final Integer[] levelOrder) {
        if (levelOrder.length == 0 || levelOrder[0] == null) {
            return null;
        }
        final TreeNode root = new TreeNode(levelOrder[0]);
        final Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        int i = 1;
        while (!queue.isEmpty() && i < levelOrder.length) {
            final TreeNode node = queue.poll();
            if (i < levelOrder.length && levelOrder[i] != null) {
                node.left = new TreeNode(levelOrder[i]);
                queue.offer(node.left);
            }
            i++;
            if (i < levelOrder.length && levelOrder[i] != null) {
                node.right = new TreeNode(levelOrder[i]);
                queue.offer(node.right);
            }
            i++;
        }
        return root;
    }

    private static void assertEquals(final Object expected, final Object actual, final String message) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(String.format("%s: failure; expected %s but was %s", message, expected, actual));
        }
    }
}
