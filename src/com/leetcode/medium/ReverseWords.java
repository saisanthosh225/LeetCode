package com.leetcode.medium;

public class ReverseWords {
    public static void main(String a[]) {
        char[] inputArr = {'p','e','r','f','e','c','t',' ','m','a','k','e','s',' ','p','r','a','c','t','i','c','e'};
        int n = inputArr.length;
        reverse(inputArr, 0, n -1);
        reverseWords(inputArr);
        System.out.println(inputArr);
    }

    private static void reverseWords(char[] inputArr) {
        int front, end;
        int current = 0;
        while (current < inputArr.length) {
            front = current;
            end = indexOf(inputArr, ' ', front);
            reverse(inputArr, front, end == - 1 ? inputArr.length - 1 : end - 1);
            current = end == -1 ? inputArr.length : end + 1;
        }
    }

    private static void reverse(char[] inputArr, int start, int end) {
        int i = start;
        int j = end;
        while (i < j) {
            char temp = inputArr[i];
            inputArr[i] = inputArr[j];
            inputArr[j] = temp;
            i++;
            j--;
        }
    }

    private static int indexOf(char[] inputArr, char delimiter, int start) {
        for (int i = start; i < inputArr.length; i++) {
            if (inputArr[i] == delimiter) {
                return i;
            }
        }

        return - 1;
    }
}
