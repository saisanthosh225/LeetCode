package com.leetcode.easy;

public class HeightBalancedBST {
	public static void main(String a[]) {
	    int[] inputArray = {-10,-3,0,5,9};
		System.out.println(createBST(inputArray, 0, inputArray.length - 1));
	}
	
	static TreeNode createBST(int[] nums, int begIndex, int endIndex) {
		if (begIndex > endIndex) {
            return null;
        }
        int midLength = (begIndex + endIndex)/2;
        int midElement = nums[midLength];
        TreeNode temp = new TreeNode(midElement);
        temp.left = createBST(nums, begIndex, midLength -1);
        temp.right = createBST(nums, midLength + 1, endIndex);
        
        return temp;
	}
}
