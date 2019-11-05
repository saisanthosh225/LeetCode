package com.leetcode.medium;

public class SortColors {
    public static void main(String a[]) {
        int[] nums = { 2, 0, 2, 1, 1, 0 };
        System.out.println(sortColors(nums));
    }

    private static int[] sortColors(int[] nums) {
        if (nums.length == 0) {
            return nums;
        }
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;
        int temp;
        while (mid <= high) {
            switch (nums[mid]) {
                case 0:
                    temp = nums[low];
                    nums[low] = nums[mid];
                    nums[mid] = temp;
                    low++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    temp = nums[high];
                    nums[high] = nums[mid];
                    nums[mid] = temp;
                    high--;
                    break;
            }
        }

        return nums;
    }
}
