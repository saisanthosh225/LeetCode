package com.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Permutations {
    public static void main(String a[]) {
        int[] nums = {1, 2, 3};
        System.out.println(permuteArray(nums));
        System.out.println(permuteString("abc"));
    }

    private static List<List<Integer>> permuteArray(int[] nums) {
        List<List<Integer>> results = new ArrayList<>();
        getPermutation(0, nums, results);
        return results;
    }

    private static void getPermutation(int startIndex, int[] nums, List<List<Integer>> results) {
        if (startIndex >= nums.length) {
            List<Integer> result = new ArrayList<>();
            for (int i = 0; i < nums.length; i++) {
                result.add(nums[i]);
            }
            results.add(result);
        } else {
            for (int i = startIndex; i < nums.length; i++) {
                swap(nums, startIndex, i);
                getPermutation(startIndex + 1, nums, results);
                swap(nums, startIndex, i);
            }
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static List<String> permuteString(String str) {
        List<String> results = new ArrayList<>();
        int n = str.length();
        if (n == 0) {
            return results;
        }
        stringPermutations("", str, results);
        return results;
    }

    private static void stringPermutations(String prefix, String suffix, List<String> results) {
        if (suffix.length() == 0) {
            results.add(prefix);
        } else {
            for (int i = 0 ; i < suffix.length(); i++) {
                stringPermutations(
                        prefix + suffix.charAt(i),
                        suffix.substring(0, i) + suffix.substring(i + 1, suffix.length()),
                        results);
            }
        }
    }
}
