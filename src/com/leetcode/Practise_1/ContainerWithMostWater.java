package com.leetcode.amazon;

public class ContainerWithMostWater {
    public static void main(String a[]) {
        int[] height = { 1,8,6,2,5,4,8,3,7 };
        System.out.println(maxArea(height));
        System.out.println(maxAreaOneLoop(height));
    }

    private static int maxArea(int[] height) {
        if (height.length == 0) {
            return 0;
        }

        int max = 0;
        int n = height.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                max = Math.max(max, (j - i) * Math.min(height[i], height[j]));
            }
        }

        return max;
    }

    private static int maxAreaOneLoop(int[] height) {
        if (height.length == 0) {
            return 0;
        }

        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;
        while (left < right) {
            if (height[left] < height[right]) {
                maxArea = Math.max(maxArea, (right - left) * height[left]);
                left++;
            } else {
                maxArea = Math.max(maxArea, (right - left) * height[right]);
                right--;
            }
        }

        return maxArea;
    }
}
