package com.leetcode.medium;

public class MaxProductSubArray {
    public static void main(String[] args) {
        int[] nums = {0, 2};
        System.out.print(maxProduct(nums));
    }

    private static int maxProduct(int[] nums) {
        int n = nums.length;
        int[][] pArr = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++ ) {
                if (i == j) {
                    pArr[i][j] = nums[i];
                }
            }
        }

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++ ) {
                int currentProduct = pArr[i][j];
                if (currentProduct == 0 && j - 1 >= 0) {
                    currentProduct = pArr[i][j - 1] * nums[j];
                    pArr[i][j] = currentProduct;
                }
                if (currentProduct > max) {
                    max = currentProduct;
                }
            }
        }

        return max;
    }
}
