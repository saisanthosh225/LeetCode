package com.leetcode.easy;

import java.util.Random;

public class ShuffleAnArray {
	static int[] nums;
	static int noOfRotations;
	
	public ShuffleAnArray(int[] nums) {
		this.nums = nums;
		this.noOfRotations = 0;
	}
	
	public static void main(String a[]) {
		int[] nums = {-6,10,184};
		ShuffleAnArray obj = new ShuffleAnArray(nums);
		System.out.println(obj.shuffle());
		System.out.println(obj.reset());
		System.out.println("");
	}
	
	/** Resets the array to its original configuration and return it. */
    static int[] reset() {
    	int i = 0;
    	while (i < noOfRotations && i < nums.length - 1) {
            int temp = nums[i + 1];
            nums[i + 1] = nums[i];
            nums[i] = temp;
            i++;
            noOfRotations--;
        }
        
        return nums;
    }
    
    /** Returns a random shuffling of the array. */
    static int[] shuffle() {
    	if (nums.length == 0 || nums.length == 1) {
            return nums;
        }
        Random rand = new Random();
        int randomNum  = rand.nextInt(nums.length) + 1;
        for (int i = 0; i < randomNum && i < nums.length - 1; i++) {
            int temp = nums[i + 1];
            nums[i + 1] = nums[i];
            nums[i] = temp;
            noOfRotations++;
        }
        
        return nums;
    }
}
