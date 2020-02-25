package com.leetcode.medium;

import java.util.*;

public class KSmallestpairs {
    static class ArrayComparator implements Comparator<int[]> {
        public int compare(int[] a, int[] b) {
            if (a[0] + a[1] < b[0] + b[1])
                return -1;
            else if (a[0] + a[1] > b[0] + b[1])
                return 1;
            return 0;
        }
    }

    public static void main(String a[]) {
        int[] nums1 = {1,7,11};
        int[] nums2 = {2,4,6};
        System.out.println(kSmallestPairsTreeMap(nums1, nums2, 3));
        System.out.println(kSmallestPairs(nums1, nums2, 3));
    }

    private static List<List<Integer>> kSmallestPairsTreeMap(int[] nums1, int[] nums2, int k) {
        TreeMap<Integer, List<List<Integer>>> treeMap = new TreeMap<>();
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                int sum = nums1[i] + nums2[j];
                List<Integer> list = new ArrayList<>();
                list.add(nums1[i]);
                list.add(nums2[j]);
                if (treeMap.containsKey(sum)) {
                    List<List<Integer>> temp = treeMap.get(sum);
                    temp.add(list);
                    treeMap.put(sum, temp);
                } else {
                    List<List<Integer>> temp = new ArrayList<>();
                    temp.add(list);
                    treeMap.put(sum, temp);
                }
            }
        }

        List<List<Integer>> result = new ArrayList<>();
        int count = 0;
        for (Map.Entry<Integer,List<List<Integer>>> entry: treeMap.entrySet()) {
            if (count >= k) {
                break;
            }
            List<List<Integer>> value = entry.getValue();
            for (int i = 0; i < value.size() && count < k; i++) {
                result.add(value.get(i));
                count++;
            }
        }

        return result;
    }

    private static List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> result = new ArrayList<>();

        int len1 = nums1.length;
        int len2 = nums2.length;
        if (len1 == 0 || len2 == 0 || k == 0) {
            return result;
        }

        PriorityQueue<int[]> queue = new PriorityQueue<>(new ArrayComparator());
        for (int i = 0; i < len1; i++) {
            queue.add(new int[] { nums1[i], nums2[0], 0 });
        }

        while (!queue.isEmpty() && k > 0) {
            int[] temp = queue.poll();
            int index = temp[2];
            List<Integer> list = new ArrayList<>();
            list.add(temp[0]);
            list.add(temp[1]);
            result.add(list);
            k--;

            if (index + 1 < len2) {
                queue.add(new int[] { temp[0], nums2[index + 1], index + 1 });
            }
        }

        return result;
    }
}
