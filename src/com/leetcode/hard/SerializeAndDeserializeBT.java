package com.leetcode.hard;

import com.sun.source.tree.Tree;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.TreeMap;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    public TreeNode(int x) {
        val = x;
    }
}

public class SerializeAndDeserializeBT {
    public static void main(String a[]) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(5);
        String data = serialize(root);
        System.out.println(data);
        System.out.println(deserialize(data));
    }

    // Encodes a tree to a single string.
    private static String serialize(TreeNode root) {
        if (root == null) {
            return null;
        }

        String data = "";
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            if (current != null) {
                data = data + current.val + ",";
                queue.add(current.left);
                queue.add(current.right);
            } else {
                data = data + null + ",";
            }
        }
        System.out.println(data);
        return data.substring(0, data.length() - 1);
    }

    // Decodes your encoded data to tree.
    private static TreeNode deserialize(String data) {
        if (data == null || data.length() == 0) {
            return null;
        }
        String[] values = data.split(",");
        TreeNode root = new TreeNode(Integer.parseInt(values[0]));
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        for (int i = 0; i < values.length; i++) {
            if (values[i] != null) {
                int left = 2 * i + 1;
                int right = 2 * i + 2;
                TreeNode current = queue.poll();
                if (left < values.length && !values[left].equals("null") && current != null) {
                    TreeNode leftNode = new TreeNode(Integer.parseInt(values[left]));
                    queue.add(leftNode);
                    current.left = leftNode;
                }

                if (right < values.length && !values[right].equals("null") && current != null) {
                    TreeNode rightNode = new TreeNode(Integer.parseInt(values[right]));
                    queue.add(rightNode);
                    current.right = rightNode;
                }
            }
        }

        return root;
    }
}
