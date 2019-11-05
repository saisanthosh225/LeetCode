package com.leetcode.medium;

public class SearchForRange {
    public static void main(String a[]) {
        int[] nums = { 2,2};
        System.out.println(searchRange(nums, 2));
    }

    private static int[] searchRange(int[] nums, int target) {
        int[] result = new int[2];
        result[0] = -1;
        result[1] = -1;
        if (nums.length == 0) {
            return result;
        }

        int n = nums.length;
        result[0] = first(0, n - 1, nums, n, target);
        result[1] = last(0, n - 1, nums, n, target);
        return result;
    }

    private static int first(int start, int end, int[] nums, int n, int target) {
        if (start <= end) {
            int mid = start + (end - start)/2;
            if (nums[mid] == target && (mid == 0 || nums[mid - 1] < target)) {
                return mid;
            } else if (nums[mid] < target) {
                return first(mid + 1, end, nums, n, target);
            } else {
                return first(start, mid - 1, nums, n, target);
            }
        }

        return -1;
    }

    private static int last(int start, int end, int[] nums, int n, int target) {
        if (start <= end) {
            int mid = start + (end - start)/2;
            if (nums[mid] == target && (mid == n - 1 || nums[mid + 1] > target)) {
                return mid;
            } else if (nums[mid] <= target) {
                return last(mid + 1, end, nums, n, target);
            } else {
                return last(start, mid - 1, nums, n, target);
            }
        }

        return -1;
    }
}
