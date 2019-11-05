package com.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

public class MissingRange {
    public static void main(String[] args) {
        int[] nums = {-1};
        System.out.print(missingRange(nums, -2, -1));
    }

    private static List<String> missingRange(int[] nums, int lower, int upper) {
        List<String> result = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            StringBuilder builder = new StringBuilder("");
            if (lower == upper) {
                builder.append(lower);
            } else {
                builder.append(lower + "->" + upper);
            }
            result.add(builder.toString());
            return result;
        }
        int n = nums.length;
        int index = getLow(0, n - 1, nums, lower);
        int x = lower;
        while (index < n && x <= upper) {
            if (nums[index] != x) {
                StringBuilder builder = new StringBuilder("");
                builder.append(x);
                if (x - nums[index] + 1 != 0) {
                    int temp = nums[index] - 1;
                    builder.append("->" + temp);
                    x = nums[index];
                } else {
                    x++;
                }
                result.add(builder.toString());
            } else {
                index++;
                x++;
            }
        }

        if (x <= upper ) {
            StringBuilder builder = new StringBuilder("");
            if (x == upper) {
                builder.append(x);
            } else {
                builder.append(x + "->" + upper);
            }
            result.add(builder.toString());
        }
        return result;
    }


    private static int getLow(int low, int high, int[] nums, int lower) {
        int mid = low + (high - low)/2;
        while (low < high) {
            if (nums[mid] >= lower) {
                return getLow(low, mid, nums, lower);
            } else {
                return getLow(mid, high, nums, lower);
            }
        }

        return low;
    }
}
