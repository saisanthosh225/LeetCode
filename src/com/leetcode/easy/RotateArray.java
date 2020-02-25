package com.leetcode.easy;

public class RotateArray {
    public static void main(String a[]) {
        int[] nums = {1, 2};
        // O(n2) time, O(1) space
        //rotate(nums, 3);
        // O(n) time, O(n) space
        //rotate1(nums, 3);
        // O(n) time, O(1) space
        rotate2(nums, 3);
    }

    private static void rotate(int[] nums, int k) {
        int n = nums.length;
        if (n == 0 || k == 0) {
            return;
        }

        while (k > 0) {
            moveItems(nums, nums[n - 1]);
            k--;
        }
    }

    private static void moveItems(int[] nums, int item) {
        for (int i = 0; i < nums.length; i++) {
            int temp = nums[i];
            nums[i] = item;
            item = temp;
        }
    }

    private static void rotate1(int[] nums, int k) {
        int[] temp = nums.clone();
        for (int i = 0; i < nums.length; i++) {
            nums[(i + k) % nums.length] = temp[i];
        }
    }

    private static void rotate2(int[] nums, int k) {
        k =  k % nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    private static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
