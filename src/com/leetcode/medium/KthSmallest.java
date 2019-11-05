package com.leetcode.medium;

public class KthSmallest {
    public static void main(String a[]) {
        BinarySearchTree bst = new BinarySearchTree();
        Integer[] inputArray1 = {5,3,6,2,4,null,null,1};
        bst.constructBSTFromArray(inputArray1);
        System.out.println(kthSmallest(bst.root, 3));
    }

    private static int kthSmallest(TreeNode root, int k) {
        int count = 0;
        int kthSmallest = Integer.MIN_VALUE;
        TreeNode current = root;
        while (current != null) {
            if (current.left == null) {
                count++;
                if (count == k) {
                    kthSmallest = current.data;
                }
                current = current.right;
            } else {
                TreeNode temp = current.left;
                while (temp.right != null) {
                    temp = temp.right;
                    if (temp.right == null) {
                        temp.right = current;
                        current = current.left;
                    } else {
                        temp.right = null;
                        count++;
                        if (count == k) {
                            kthSmallest = current.data;
                        }
                        current = current.right;
                    }
                }
            }
        }

        return kthSmallest;
    }
}
