package com.leetcode.medium;

import java.util.LinkedList;
import java.util.Queue;

public class MaxDepth {
    public static void main(String a[]) {
        BinaryTree binaryTree = new  BinaryTree();
        Integer[] nums = {3,9,20,null, null,15,7};
        binaryTree.insert(nums);
        System.out.println(maxDepthItr(binaryTree.root));
        int height = 0;
        System.out.println(Math.max(heightOfSubTree(binaryTree.root.left, height + 1),
                heightOfSubTree(binaryTree.root.right, height + 1)));
    }

    private static int maxDepthItr(TreeNode root) {
        int height = 0;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (1 == 1) {
            int nodeCount = queue.size();
            if (nodeCount == 0) {
                return height;
            }

            height += 1;
            while (nodeCount > 0) {
                TreeNode temp = queue.remove();
                if (temp.left != null) {
                    queue.add(temp.left);
                }
                if (temp.right != null) {
                    queue.add(temp.right);
                }
                nodeCount--;
            }
        }
    }

    private static int heightOfSubTree(TreeNode node, int length) {
        if (node == null) {
            return length;
        }

        return Math.max(heightOfSubTree(node.left, length + 1), heightOfSubTree(node.right, length + 1));
    }
}
