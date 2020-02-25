package com.leetcode.hard;

import java.util.HashMap;
import java.util.Map;

public class FirstMissingPositive {
    public static void main(String a[]) {
        int[] nums = {1, 2, 0};
        //System.out.println(firstMissingPositive(nums));
        System.out.println(firstMissingPositiveConstantSpace(nums));
    }

    private static int firstMissingPositive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        Map<Integer, Integer> map = new HashMap<>();
        int max = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
            if (nums[i] > 0) {
                if (map.containsKey(nums[i])) {
                    int count = map.get(nums[i]);
                    map.put(nums[i], count + 1);
                } else {
                    map.put(nums[i], 1);
                }
            }
        }

        int result = 1;
        for (int i = result; i <= max; i++) {
            if (!map.containsKey(i)) {
                return i;
            }
        }

        return max > 0 ? max + 1 : 1;
    }

    private static int firstMissingPositiveConstantSpace(int[] nums) {
        if (nums.length == 0) {
            return 1;
        }

        boolean isOnePresent = false;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                isOnePresent = true;
                break;
            }
        }

        if (!isOnePresent) {
            return 1;
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] <= 0 || nums[i] > nums.length) {
                nums[i] = 1;
            }
        }

        for (int i = 0; i < nums.length; i++) {
            int curr = Math.abs(nums[i]);
            if (curr == nums.length) {
                nums[0] = -Math.abs(nums[0]);
            } else {
                nums[curr] = -Math.abs(nums[curr]);
            }
        }

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > 0) {
                return i;
            }
        }

        if (nums[0] > 0) {
            return nums.length;
        }

        return nums.length + 1;
    }
}
