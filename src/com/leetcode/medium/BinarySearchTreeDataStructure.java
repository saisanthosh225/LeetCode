package com.leetcode.medium;


public class BinarySearchTreeDataStructure {
    public static void main(String a[]) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(50);
        bst.insert(30);
        bst.insert(20);
        bst.insert(40);
        bst.insert(70);
        bst.insert(60);
        bst.insert(80);

        bst.inorder();
        bst.preorder();
        bst.postorder();
        bst.levelorder();
        bst.levelorderUsingQueue();
        bst.inOrderUsingStack();

        Integer[] inputArray1 = {10, 5, 1, 7, 40, 50};
        bst.constructBSTFromArray(inputArray1);

        System.out.println("Max Depth of a BST------>" + bst.maxDepth());

        BinaryTree binaryTree = new BinaryTree();
        Integer[] inputArray = {1, 2, 3, 4, 5, 6, 6, 6, 6};
        binaryTree.insert(inputArray);

        System.out.println("Is Valid BST---->" + binaryTree.isValidBST());
    }
}