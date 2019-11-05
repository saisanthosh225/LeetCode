package com.leetcode.medium;

public class PeakElement {
    public static void main(String a[]) {
        int[] nums = { 3, 2, 1 };
        int n = nums.length;
        System.out.println(getPeakElement(0, n - 1, nums, n));
    }

    private static int getPeakElement(int start, int end, int[] nums, int n) {
        int mid = start + (end - start)/2;
        if ((mid == 0 || nums[mid] >= nums[mid - 1]) && (mid == n - 1 || nums[mid] > nums[mid + 1])) {
            return mid;
        } else if (mid > 0 && nums[mid] < nums[mid - 1]) {
            return getPeakElement(start, mid - 1, nums, n);
        }

        return getPeakElement(mid + 1, end, nums, n);
    }
}
