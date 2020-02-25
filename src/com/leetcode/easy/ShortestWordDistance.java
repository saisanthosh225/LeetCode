package com.leetcode.easy;

public class ShortestWordDistance {
    public static void main(String a[]) {
        String[] words = {"this","is","a","long","sentence","is","fun","day","today","sunny","weather","is","a","day","tuesday","this","sentence","run","running","rainy"};
        System.out.println(shortestDistance(words, "weather", "long"));
    }

    private static int shortestDistance(String[] words, String word1, String word2) {
        int start = 0;
        int end = 0;
        boolean firstFound = false;
        boolean secondFound = false;
        int minDistance = Integer.MAX_VALUE;
        for (int i = 0; i < words.length; i++) {
            if (word1.equals(words[i])) {
                start = i;
                firstFound = true;
            }

            if (word2.equals(words[i])) {
                end = i;
                secondFound = true;
            }

            int distance = Math.abs(start - end);
            if (firstFound && secondFound && distance < minDistance) {
                minDistance = distance;
            }
        }

        return minDistance;
    }
}
