package com.leetcode.microsoft;

import java.util.Arrays;

public class TwoSum {
    public static void main(String a[]) {
        int[] nums = { 2, 7, 11, 15 };
        System.out.println(twoSum(nums, 9));
    }

    private static int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        if (nums.length == 0) {
            return res;
        }
        for (int i = 0; i < nums.length; i++) {
            int numberToFind = target - nums[i];
            Integer secondIndex = getSecondIndex(numberToFind, i + 1, nums);
            if (secondIndex != null) {
                res[0] = i;
                res[1] = secondIndex;
                break;
            }
        }

        return res;
    }

    private static Integer getSecondIndex(int number, int index, int[] nums) {
        for (int i = index; i < nums.length; i++) {
            if (nums[i] == number) {
                return i;
            }
        }

        return null;
    }
}
