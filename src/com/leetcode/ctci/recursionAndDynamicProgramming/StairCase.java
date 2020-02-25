package com.leetcode.ctci.recursionAndDynamicProgramming;

public class StairCase {
    public static void main(String a[]) {
        System.out.println(stairCase(4));
    }

    private static int stairCase(int num) {
        int[] noOfWays = new int[num + 1];
        noOfWays[0] = 1;
        noOfWays[1] = 1;
        noOfWays[2] = 2;
        for (int i = 3; i <=num; i++) {
            noOfWays[i] = noOfWays[i - 1] + noOfWays[i - 2] + noOfWays[i - 3];
        }

        return noOfWays[num];
    }
}
