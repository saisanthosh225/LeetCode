package com.leetcode.microsoft;

public class RemoveCharacter {
    public static void main(String [] arg) {
        String str = "xxxtxxx";
        System.out.println(solution(str));
    }

    private static String solution(String message) {
        StringBuilder result = new StringBuilder("");
        int count = 1;
        char current;
        char prev = '\u0000';
        int i = 0;
        while (i < message.length()) {
            current = message.charAt(i);
            if (current == prev) {
                count+= 1;
            } else {
                count = 1;
            }
            if (count < 3) {
                result.append(current);
            }
            prev = current;
            i+=1;
        }

        return result.toString();
    }
}
