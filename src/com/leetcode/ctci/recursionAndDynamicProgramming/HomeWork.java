package com.leetcode.ctci.recursionAndDynamicProgramming;

import java.util.Arrays;
import java.util.List;

public class HomeWork {
    public static void main(String a[]) {
        Integer[] points = new Integer[] { 1,2,3,5, 8 };
        System.out.println(homeWork(Arrays.asList(points), 4));
    }

    private static int homeWork(List<Integer> points, int threshold) {
        int n = points.size();
        int[] maxScores = new int[n];
        maxScores[0] = points.get(0);
        maxScores[1] = points.get(1) - points.get(0);
        maxScores[2] = points.get(2) - points.get(0);
        for (int i = 1; i < n; i++) {
            int value;
            if (i + 1 < n) {
                value = (points.get(i + 1) - points.get(i)) + maxScores[i];
                maxScores[i + 1] = value;
                if (value == threshold) {
                    break;
                }
            }
            if (i + 2 < n) {
                value = (points.get(i + 2) - points.get(i)) + maxScores[i];
                maxScores[i + 2] = value;
                if (value == threshold) {
                    break;
                }
            }

        }

        int length = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (maxScores[i] == threshold) {
                length = i + 1;
                break;
            }
        }

        return (length - 2) / 2 + 2;
    }
}
