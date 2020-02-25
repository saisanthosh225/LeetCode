package com.leetcode.medium;

import java.util.Arrays;
import java.util.List;

public class MedianOfSortedArrays {
    public static void main(String a[]) {
        int[] nums1 = { 1, 12, 15, 26, 38};
        int[] nums2 = { 2, 13, 17, 30, 45};
        System.out.println(medianOfEqualSizedArrays(nums1, nums2));
    }

    private static int medianOfEqualSizedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        return getMedian(nums1, nums2, n);
    }

    private static int getMedian(int[] nums1, int[] nums2, int n) {
        if (n == 0) {
            return -1;
        }
        if (n == 1) {
            return (nums1[0] + nums2[1]) / 2;
        }
        if (n == 2) {
            return (Math.max(nums1[0], nums2[0]) + Math.min(nums1[1], nums2[1])) / 2;
        }

        int m1 = median(nums1, n);
        int m2 = median(nums2, n);

        if (m1 == m2) {
            return m1;
        } else if (m1 > m2) {
            if (n % 2 == 0) {
                return getMedian(updateArray(nums1,n/2 - 1, true), updateArray(nums2,n/2 - 1, false), n - n / 2 + 1);
            }
            return getMedian(updateArray(nums1,n/2, true), updateArray(nums2,n/2, false), n - n/2);
        }

        if (n % 2 == 0) {
            return getMedian(updateArray(nums1,n/2 - 1, false), updateArray(nums2,n/2 - 1, true), n - n / 2 + 1);
        }
        return getMedian(updateArray(nums1,n/2, false), updateArray(nums2,n/2, true), n - n/2);
    }

    private static int median(int[] nums, int n) {
        if (n % 2 == 0) {
            return (nums[n/2] + nums[n/2 - 1]) / 2;
        }

        return nums[n/2];
    }

    private static int[] updateArray(int[] nums, int n, boolean leftToRight) {
        if (leftToRight) {
            for (int i = n + 1; i < nums.length; i++) {
                nums[i] = 0;
            }
            return nums;
        }

        int j = 0;
        for (int i = n; i < nums.length; i++) {
            nums[j] = nums[i];
            j++;
        }
        return nums;
    }
}
