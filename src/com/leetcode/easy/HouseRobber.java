package com.leetcode.easy;

public class HouseRobber {
	public static void main(String a[]) {
		int[] nums = {2,1,1,2};
		System.out.println(houseRobber(nums));
	}
	
	static int houseRobber(int[] nums) {
		if(nums.length==0) return 0;
		int prev = 0;
        int cur = nums[0];
        
        for (int i = 2; i <= nums.length; i++) {
            int temp = Math.max(cur , nums[i-1] + prev);
            
            prev = cur;
            cur = temp;
        }
        
        return cur;
	}
}
