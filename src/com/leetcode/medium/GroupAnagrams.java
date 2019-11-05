package com.leetcode.medium;

import java.util.*;

public class GroupAnagrams {
    public static void main(String[] args) {
        String[] matrix = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.print(groupAnagrams(matrix));
    }

    private static List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> groupedAnagrams = new ArrayList<>();
        Map<String, List<Integer>> anagramMap = new HashMap<>();
        if (strs == null || strs.length == 0) {
            return groupedAnagrams;
        }

        for (int i = 0; i < strs.length; i++) {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String sortedString = String.valueOf(chars);
            if (anagramMap.containsKey(sortedString)) {
                List<Integer> indices  = new ArrayList<>(anagramMap.get(sortedString));
                indices.add(i);
                anagramMap.put(sortedString, indices);
            } else {
                anagramMap.put(sortedString, Arrays.asList(i));
            }
        }

        for (Map.Entry<String, List<Integer>> entry: anagramMap.entrySet()) {
            List<String> anagrams = new ArrayList<>();
            List<Integer> indices = entry.getValue();
            for (int i = 0; i < indices.size(); i++) {
                anagrams.add(strs[indices.get(i)]);
            }
            groupedAnagrams.add(anagrams);
        }

        return groupedAnagrams;
    }
}
