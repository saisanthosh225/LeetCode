package com.leetcode.google;

public class BinaryTreeMaxPath {
    static int max = Integer.MIN_VALUE;

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            this.val = x;
        }
    }

    public static void main(String a[]) {
        TreeNode node = new TreeNode(-10);
        node.left = new TreeNode(9);
        node.right = new TreeNode(20);
        node.right.left = new TreeNode(15);
        node.right.right = new TreeNode(7);
        System.out.println(maxPathSum(node));
    }

    private static int maxPathSum(TreeNode root) {
        maxGain(root);
        return max;
    }

    private static int maxGain(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftGain = Math.max(maxGain(node.left), 0);
        int rightGain = Math.max(maxGain(node.right), 0);

        int newSum = node.val + leftGain + rightGain;

        max = Math.max(max, newSum);

        return node.val + Math.max(leftGain, rightGain);
    }
}
