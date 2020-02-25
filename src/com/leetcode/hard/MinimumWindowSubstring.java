package com.leetcode.hard;

import java.util.HashMap;
import java.util.Map;

public class MinimumWindowSubstring {
    public static void main(String a[]) {
        System.out.println(minWindow("ADOBECODEBANC", "ABC"));
    }

    private static String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }
        Map<Character, Integer> tmap = new HashMap<>();
        Map<Character, Integer> smap = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {
            Integer temp = tmap.putIfAbsent(t.charAt(i), 1);
            if (temp != null) {
                tmap.put(t.charAt(i), temp + 1);
            }
        }

        int left = 0;
        int right = 0;
        int totalCharFrequenciesToMatch = tmap.size();
        int charFrequenciesInWindowThatMatch = 0;
        int minWindowLengthSeenSoFar = Integer.MAX_VALUE;
        String minWindow = "";
        while (right < s.length()) {
            /*
      Add the character on the right pointer to the hashtable that maps the characters seen
      in the window to their occurrence count
    */
            char characterAtRightPointer = s.charAt(right);
            Integer noOfOccurences = smap.getOrDefault(characterAtRightPointer, 0);
            smap.put(characterAtRightPointer, noOfOccurences + 1);

    /*
      Is this character part of the requirement?
    */
            boolean rightCharIsARequirement = tmap.containsKey(characterAtRightPointer);
            if (rightCharIsARequirement) {
      /*
        Does the current window frequency match the required frequency?
      */
                if (tmap.get(characterAtRightPointer).intValue() == smap.get(characterAtRightPointer).intValue()) {
        /*
          If so then we have one more frequency requirement that matches...remember when:
          'totalCharFrequenciesToMatch' == 'charFrequenciesInWindowThatMatch' then we know that
          we have a satisfying window
        */
                    charFrequenciesInWindowThatMatch++;
                }
            }

    /*
      Does this window satisfy? Ok...if it does try contracting the left pointer inward until
      we go over the right pointer.
    */
            while (charFrequenciesInWindowThatMatch == totalCharFrequenciesToMatch && left <= right) {

      /*
        Put these things in plain English so you don't get confused
      */
                char characterAtLeftPointer = s.charAt(left);
                int windowSize = right - left + 1;

      /*
        Have we beat the best satisfiable window seen so far? Ok...if so then update
        the tracking variables
      */
                if (windowSize < minWindowLengthSeenSoFar) {
                    minWindowLengthSeenSoFar = windowSize;
                    minWindow = s.substring(left, right + 1);
                }

      /*
        This character will get contracted out. It won't be in the window anymore once
        left moves forward.
      */
                smap.put(characterAtLeftPointer, smap.get(characterAtLeftPointer) - 1);

      /*
        Was this character part of the requirement? If so then its frequency changing matters to us.
      */
                boolean leftCharIsARequirement = tmap.containsKey(characterAtLeftPointer);
                if (leftCharIsARequirement) {
        /*
          Does the character frequence count not fall below the threshold of satisfying?
        */
                    boolean characterFailsRequirement = smap.get(characterAtLeftPointer) <
                            tmap.get(characterAtLeftPointer);

                    if (characterFailsRequirement) {
          /*
            If so then we have one less character frequency mapping in the window that matches
          */
                        charFrequenciesInWindowThatMatch--;
                    }
                }

      /*
        Move the left point forward. We will keep going until the window no longer satisfies.
      */
                left++;
            }

    /*
      We have moved left as far as it could go. It either led to a window that no longer
      satisfied or left passed the right pointer. Either way...advance the right pointer.
    */
            right++;
        }

        return minWindow;
    }

    private static boolean isPresent(Map<Character, Integer> smap, Map<Character, Integer> tmap) {
        for (Map.Entry<Character,Integer> entry : tmap.entrySet()) {
            Integer noOfOccurences = smap.get(entry.getKey());
            if (noOfOccurences == null || noOfOccurences != entry.getValue()) {
                return false;
            }
        }

        return true;
    }
}
