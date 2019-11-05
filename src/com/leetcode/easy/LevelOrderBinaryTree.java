package com.leetcode.easy;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LevelOrderBinaryTree {
	public static void main(String a[]) {
		BinaryTree binaryTree = new BinaryTree();
	    Integer[] inputArray = {1,2,2,3,4,4,3,5,6,7,8,8,7,6,5};
	    binaryTree.insert(inputArray);
		System.out.println(levelOrderList(binaryTree.root));
	}
	
	static List<List<Integer>> levelOrderList(TreeNode root) {
		if (root == null) {
            return new ArrayList<List<Integer>>();
        }
		
        List<List<Integer>> result = new ArrayList<List<Integer>>();
        Queue<TreeNode> queue = new LinkedList<TreeNode>();
        queue.add(root);
        while(!queue.isEmpty()) {
            List<Integer> levelElements = new ArrayList<Integer>();
            int queueSize = queue.size();
            for (int i = 0; i < queueSize; i++) {
            	TreeNode temp = queue.poll();
                levelElements.add(temp.data);
                
                if (temp.left != null) {
                    queue.add(temp.left);
                }
                
                if (temp.right != null) {
                    queue.add(temp.right);
                }
            } 
            
            result.add(levelElements);
        }
        
        return result;
	}

}
