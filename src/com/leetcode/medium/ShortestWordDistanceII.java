package com.leetcode.medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class WordDistance {
    private String[] words;
    private Map<String, List<Integer>> wordMap;

    public WordDistance(String[] words) {
        this.words = words;
        wordMap = new HashMap<>();
        int index = 0;
        for (String word : this.words) {
            List list = wordMap.getOrDefault(word, new ArrayList<>());
            list.add(index);
            wordMap.put(word, list);
            index++;
        }
    }

    public int shortest(String word1, String word2) {
        int min = Integer.MAX_VALUE;
        List<Integer> word1Occ = wordMap.get(word1);
        List<Integer> word2Occ = wordMap.get(word2);
        int i = 0;
        int j = 0;
        while (i < word1Occ.size() && j <  word2Occ.size()) {
            int diff = Math.abs(word1Occ.get(i) - word2Occ.get(j));
            if (diff < min) {
                min = diff;
            }
            if (word1Occ.get(i) < word1Occ.get(j)) {
                i++;
            } else {
                j++;
            }
        }

        return min;
    }
}

public class ShortestWordDistanceII {
    public static void main(String a[]) {
        String[] words = {"practice","makes","perfect","coding","makes"};
        WordDistance obj = new WordDistance(words);
        System.out.println(obj.shortest("coding", "practice"));
    }
}
