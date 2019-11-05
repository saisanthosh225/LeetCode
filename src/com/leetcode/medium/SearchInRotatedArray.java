package com.leetcode.medium;

public class SearchInRotatedArray {
    public static void main(String a[]) {
        int[] nums = { 3,5,1 };
        System.out.println(search(nums, 3));
    }

    private static int search(int[] nums, int target) {
        int n = nums.length;
        if (nums.length == 0) {
            return -1;
        }

        int pivot = findPivot(0, n - 1, nums);
        if (pivot == -1) {
            return binarySearch(0, n - 1, nums, target);
        }
        if (target == nums[pivot]) {
            return pivot;
        }
        if (target < nums[0]) {
            return binarySearch(pivot + 1, n - 1, nums, target);
        }
        return binarySearch(0, pivot - 1, nums, target);
    }

    private static int findPivot(int low, int high, int[] nums) {
        if (high < low ) {
            return -1;
        }

        if (high == low) {
            return -1;
        }

        int mid = low + (high - low)/2;

        if (low < mid && nums[mid] < nums[mid - 1]) {
            return mid -1;
        }

        if (mid < high && nums[mid] > nums[mid + 1]) {
            return mid;
        }

        if (nums[low] >= nums[mid]) {
            return findPivot(low, mid - 1, nums);
        }

        return findPivot(mid + 1, high, nums);
    }

    private static int binarySearch(int low, int high, int[] nums, int target) {
        if (high < low) {
            return -1;
        }

        int mid = low + (high - low)/2;
        if (nums[mid] == target) {
            return mid;
        }

        if (target > nums[mid]) {
            return binarySearch(mid + 1, high, nums, target);
        }

        return binarySearch(low, mid -1, nums, target);
    }
}
