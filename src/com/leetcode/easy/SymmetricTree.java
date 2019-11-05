package com.leetcode.easy;

import java.util.LinkedList;
import java.util.Queue;

public class SymmetricTree {
	public static void main(String a[]) {
		BinaryTree binaryTree = new BinaryTree();
	    Integer[] inputArray = {1,2,2,3,4,4,3,5,6,7,8,8,7,6,5};
	    binaryTree.insert(inputArray);
	    System.out.println("Recursive Approach --->" + isMirrorImageRec(binaryTree.root, binaryTree.root));
	    System.out.println("Iterative Approach---->" + isMirrorImageItr(binaryTree.root));
	}
	
	static boolean isMirrorImageRec(TreeNode root1, TreeNode root2) {
		if (root1 == null && root2 == null) {
			return true;
		}
		
		if (root1 !=null && root2 != null && root1.data == root2.data) {
			return isMirrorImageRec(root1.left, root2.right) && isMirrorImageRec(root1.right, root2.left);
		}
		
		return false;
	}
	
	static boolean isMirrorImageItr(TreeNode root) {
		if (root == null) {
			return true;
		}
		
		if (root.left != null && root.right != null && root.left.data != root.right.data) {
			return false;
		}
		
		Queue<TreeNode> queue = new LinkedList<TreeNode>();
		queue.add(root.left);
		queue.add(root.right);
		while (!queue.isEmpty()) {
			TreeNode temp1 = queue.poll();
			TreeNode temp2 = queue.poll();
			if (temp1 != null && temp2 != null && temp1.data == temp2.data) {
				if (temp1.left != null && temp2.left != null
						&& temp1.right != null && temp2.right != null) {
					queue.add(temp1.left);
					queue.add(temp2.right);
					queue.add(temp1.right);
					queue.add(temp2.left);
				}
			} else {
				return false;
			}
		}
		
		return true;
	}
}
