package com.leetcode.easy;

import java.util.*;

public class IntersectionOfArrays {
    public static void main(String a[]) {
        int[] nums1 = {1,2,2,1};
        int[] nums2 = {2,2};
        //System.out.println(intersect(nums1, nums2));
        System.out.println(intersectDuplicates(nums1, nums2));
    }

    private static int[] intersect(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        if (n1 == 0) {
            return nums2;
        }

        if (n2 == 0) {
            return nums1;
        }

        if (n2 > n1) {
            int[] tempArray = nums2;
            nums2 = nums1;
            nums1 = tempArray;

            int temp = n2;
            n2 = n1;
            n1 = temp;
        }

        Arrays.sort(nums2);
        List<Integer> commonItems = new ArrayList<>();
        for (int i = 0; i < n1; i++) {
            if (binarySearch(nums2, nums1[i], 0, n2 - 1)){
                commonItems.add(nums1[i]);
            }
        }

        int[] res = new int[commonItems.size()];
        for (int i = 0; i < commonItems.size(); i++) {
            res[i] = commonItems.get(i);
        }
        return res;
    }

    private static boolean binarySearch(int[] nums, int num, int start, int end) {
        if (start > end) {
            return false;
        }

        int mid = start + (end - start)/2;
        if (num == nums[mid]) {
            return true;
        }
        if (num < nums[mid]) {
            return binarySearch(nums, num, start, mid - 1);
        }

        return binarySearch(nums, num, mid + 1, end);
    }

    private static int[] intersectDuplicates(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        if (n1 == 0) {
            return nums2;
        }

        if (n2 == 0) {
            return nums1;
        }

        Map<Integer, Integer> map1 = new HashMap<>();
        for (int i = 0; i < n1; i++) {
            if (map1.containsKey(nums1[i])) {
                map1.put(nums1[i], map1.get(nums1[i]) + 1);
            } else {
                map1.put(nums1[i], 1);
            }
        }

        Map<Integer, Integer> map2 = new HashMap<>();
        for (int i = 0; i < n2; i++) {
            if (map2.containsKey(nums2[i])) {
                map2.put(nums2[i], map2.get(nums2[i]) + 1);
            } else {
                map2.put(nums2[i], 1);
            }
        }

        List<Integer> commonItems = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map1.entrySet()) {
            if (map2.containsKey(entry.getKey())) {
                int count = Math.min(map2.get(entry.getKey()), entry.getValue());
                while (count > 0) {
                    commonItems.add(entry.getKey());
                    count--;
                }
            }
        }

        int[] res = new int[commonItems.size()];
        for (int i = 0; i < commonItems.size(); i++) {
            res[i] = commonItems.get(i);
        }
        return res;
    }
}
