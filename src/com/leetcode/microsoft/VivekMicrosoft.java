package com.leetcode.microsoft;

public class VivekMicrosoft {
    public static void main(String [] arg) {
        String str = "Codility  We test coders";
        System.out.println(solution(str, 11));
    }


    private static String solution(String message, int k) {
        int length = message.length();
        if (k >= length) {
            return message;
        }
        String[] messageArr = message.split(" ");
        String currentResult = "";
        String prevResult = "";
        for (int i = 0; i < messageArr.length; i++) {
            currentResult = currentResult + messageArr[i];
            if (i != messageArr.length - 1) {
                currentResult = currentResult + " ";
            }
            if (currentResult.length() > k) {
                return prevResult;
            }

            prevResult = currentResult;
        }

        return currentResult;
    }

}
