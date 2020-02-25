package com.leetcode.medium;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BinarySearchTree {
    TreeNode root;
    TreeNode bstRoot; // root for a constructed BST from PreOrder array

    public void insert(int data) {
        root = insertRec(root, data);
    }

    TreeNode insertRec(TreeNode root, int data) {
        if (root == null) {
            return new TreeNode(data);
        }

        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else {
            root.right = insertRec(root.right, data);
        }

        return root;
    }

    void inorder()  {
        TreeNode temp = root;
        System.out.println("-------In Order Traversal of a BST-------");
        inorderRec(temp);
    }

    void preorder()  {
        TreeNode temp = root;
        System.out.println("-------Pre Order Traversal of a BST-------");
        preorderRec(temp);
    }

    void postorder()  {
        TreeNode temp = root;
        System.out.println("-------Post Order Traversal of a BST-------");
        postorderRec(temp);
    }

    void levelorder() {
        TreeNode temp = root;
        System.out.println("-------Level Order Traversal of BST ------");
        int level = 1;
        while (level <= maxDepth()) {
            levelOrderRec(temp, level);
            level++;
        }
    }

    void levelorderUsingQueue() {
        System.out.println("-------Level Order Traversal of BST using Queue------");
        if (root == null) {
            return;
        }

        Queue<TreeNode> queue = new LinkedList<TreeNode>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode temp = queue.poll();
            System.out.println(temp.data);

            if (temp.left != null) {
                queue.add(temp.left);
            }

            if (temp.right != null ) {
                queue.add(temp.right);
            }
        }
    }

    void inOrderUsingStack() {
        System.out.println("-------In Order Traversal of BST using Stack------");
        if (root == null) {
            return;
        }

        TreeNode temp = root;
        Stack<TreeNode> stack = new Stack<TreeNode>();

        while (temp != null || stack.size() > 0) {
            while (temp != null) {
                stack.push(temp);
                temp = temp.left;
            }

            temp = stack.pop();
            System.out.println(temp.data);
            temp = temp.right;
        }
    }

    void inorderRec(TreeNode temp) {
        if (temp != null) {
            inorderRec(temp.left);
            System.out.println(temp.data);
            inorderRec(temp.right);
        }
    }

    void preorderRec(TreeNode temp) {
        if (temp != null) {
            System.out.println(temp.data);
            preorderRec(temp.left);
            preorderRec(temp.right);
        }
    }

    void postorderRec(TreeNode temp) {
        if (temp != null) {
            postorderRec(temp.left);
            postorderRec(temp.right);
            System.out.println(temp.data);
        }
    }

    void levelOrderRec(TreeNode temp, int level) {
        if (temp == null) {
            return;
        }

        if (level == 1) {
            System.out.println(temp.data);
            return;
        }

        levelOrderRec(temp.left, level - 1);
        levelOrderRec(temp.right, level - 1);
    }

    int maxDepth() {
        TreeNode temp = root;
        return maxDepthRec(temp);
    }

    int maxDepthRec(TreeNode temp) {
        if (temp == null) {
            return 0;
        }

        return Math.max(maxDepthRec(temp.left), maxDepthRec(temp.right)) + 1;
    }

    void constructBSTFromArray(Integer[] inputArray) {
        if (inputArray.length == 0) {
            return;
        }

        bstRoot = new TreeNode((int)inputArray[0]);
        Stack<TreeNode> stack = new Stack<TreeNode>();
        stack.push(bstRoot);

        for (int i = 1; i < inputArray.length; i++) {
            TreeNode tempNode = null;
            while (!stack.isEmpty() && inputArray[i] != null && inputArray[i] > stack.peek().data) {
                tempNode = stack.pop();
            }

            if (tempNode != null) {
                tempNode.right = new TreeNode(inputArray[i]);
                stack.push(tempNode.right);
            } else {
                tempNode = stack.peek();
                tempNode.left = new TreeNode(inputArray[i]);
                stack.push(tempNode.left);
            }
        }
    }
}
