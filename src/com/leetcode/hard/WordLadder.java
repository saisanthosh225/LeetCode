package com.leetcode.hard;

import java.util.*;

public class WordLadder {
    static class Node {
        String word;
        int level;

        Node(String word, int level) {
            this.word = word;
            this.level = level;
        }
    }

    public static void main(String a[]) {
        String[] wordList = {"hot","dot","dog","lot","log","cog"};
        System.out.println(ladderLength("hit", "cog", new ArrayList<>(Arrays.asList(wordList))));
        System.out.println(ladderLengthBi("hit", "cog", new ArrayList<>(Arrays.asList(wordList))));
    }

    private static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (!wordList.contains(endWord)) {
            return 0;
        }
        int n = beginWord.length();
        Map<String, List<String>> map = new HashMap<>();
        for (int i = 0 ; i < wordList.size(); i++) {
            String word = wordList.get(i);
            for (int j = 0; j < n; j++) {
                String newWord = word.substring(0, j) + "*" + word.substring(j + 1, n);
                List<String> transformations = map.getOrDefault(newWord, new ArrayList<>());
                transformations.add(word);
                map.put(newWord, transformations);
            }
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(new Node(beginWord, 1));
        Map<String, Boolean> visited = new HashMap<>();
        while (!queue.isEmpty()) {
            Node node = queue.poll();
            String word = node.word;
            int level = node.level;
            for (int i = 0; i < n; i++) {
                String newWord = word.substring(0, i) + "*" + word.substring(i + 1);
                for (String transformation : map.getOrDefault(newWord, new ArrayList<>())) {
                    if (transformation.equals(endWord)) {
                        return level + 1;
                    }

                    if (!visited.containsKey(transformation)) {
                        visited.put(transformation, true);
                        queue.add(new Node(transformation, level + 1));
                    }
                }
            }
        }

        return 0;
    }

    private static int ladderLengthBi(String beginWord, String endWord, List<String> wordList) {
        if (!wordList.contains(endWord)) {
            return 0;
        }
        int n = beginWord.length();
        Map<String, List<String>> map = new HashMap<>();
        for (int i = 0 ; i < wordList.size(); i++) {
            String word = wordList.get(i);
            for (int j = 0; j < n; j++) {
                String newWord = word.substring(0, j) + "*" + word.substring(j + 1, n);
                List<String> transformations = map.getOrDefault(newWord, new ArrayList<>());
                transformations.add(word);
                map.put(newWord, transformations);
            }
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(new Node(beginWord, 1));
        Map<String, Boolean> visited = new HashMap<>();
        while (!queue.isEmpty()) {
            Node node = queue.poll();
            String word = node.word;
            int level = node.level;
            for (int i = 0; i < n; i++) {
                String newWord = word.substring(0, i) + "*" + word.substring(i + 1);
                for (String transformation : map.getOrDefault(newWord, new ArrayList<>())) {
                    if (transformation.equals(endWord)) {
                        return level + 1;
                    }

                    if (!visited.containsKey(transformation)) {
                        visited.put(transformation, true);
                        queue.add(new Node(transformation, level + 1));
                    }
                }
            }
        }

        return 0;
    }
}
