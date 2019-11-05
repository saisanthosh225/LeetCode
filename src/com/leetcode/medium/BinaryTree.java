package com.leetcode.medium;

class BinaryTree {
    TreeNode root;

    void insert(Integer[] input) {
        root = insertRec(input, root, 0);
    }

    TreeNode insertRec(Integer[] input, TreeNode root, int i) {
        if (i < input.length) {
            TreeNode temp = new TreeNode(input[i]);
            root = temp;

            root.left = insertRec(input, root.left, 2*i + 1);
            root.right = insertRec(input, root.right, 2*i + 2);
        }

        return root;
    }

    boolean isValidBST() {
        return isValidBSTRec(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    boolean isValidBSTRec(TreeNode root, int min, int max) {
        if (root == null || root.data == null) {
            return true;
        }

        int data = root.data;
        if (data == Integer.MIN_VALUE && root.left != null) {
            return false;
        }

        if (data == Integer.MAX_VALUE && root.right != null) {
            return false;
        }

        if (data < min || data > max) {
            return false;
        }

        boolean isValidLeftSubTree = isValidBSTRec(root.left, min, data - 1);
        boolean isValidRightSubTree = isValidBSTRec(root.right, data + 1, max);

        return isValidLeftSubTree && isValidRightSubTree;
    }
}
