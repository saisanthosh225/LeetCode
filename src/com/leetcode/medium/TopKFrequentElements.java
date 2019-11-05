package com.leetcode.medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {
    public static void main(String a[]) {
        int[] nums = { 1, 1, 1, 2, 2, 3 };
        System.out.println(topKFrequentElements(nums, 2));
    }

    private static List<Integer> topKFrequentElements(int[] nums, int k) {
        List<Integer> result = new ArrayList<>();
        if (nums.length == 0 || k == 0) {
            return result;
        }
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                int count = map.get(nums[i]);
                map.put(nums[i], count + 1);
            } else {
                map.put(nums[i], 1);
            }
        }

        int max = 0;
        for (Map.Entry<Integer, Integer> entry: map.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
            }
        }

        ArrayList<Integer>[] bucket = new ArrayList[max + 1];
        for (Map.Entry<Integer, Integer> entry: map.entrySet()) {
            ArrayList<Integer> numsList = bucket[entry.getValue()];
            if (numsList == null) {
                numsList = new ArrayList<>();
                numsList.add(entry.getKey());
                bucket[entry.getValue()] = numsList;
            } else {
                numsList.add(entry.getKey());
                bucket[entry.getValue()] = numsList;
            }
        }

        for (int i = bucket.length - 1; i >= 0; i-- ) {
            if (bucket[i] != null) {
                result.addAll(bucket[i]);
                if (result.size() == k) {
                    break;
                }
            }
        }

        return result;
    }
}
