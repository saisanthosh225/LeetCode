package com.leetcode.easy;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String a[]) {
        int[] nums = { 2, 7, 11, 15 };
        System.out.println(twoSum(nums, 9));
        System.out.println(twoSum1(nums, 9));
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

    private static int[] twoSum1(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int numToFind = target - nums[i];
            if (map.containsKey(numToFind)) {
                return new int[] {i, map.get(numToFind)};
            }

            map.put(nums[i], i);
        }

        return new int[] {};
    }
}
