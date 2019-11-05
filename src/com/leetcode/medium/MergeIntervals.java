package com.leetcode.medium;

import java.util.Arrays;
import java.util.Stack;

public class MergeIntervals {

    public static void main(String a[]) {
        int[][] intervals = {{1, 4}, {2, 3}};
        int n = intervals.length;
        quickSort(0, n - 1, intervals);
        int[][] result = merge(intervals);
        System.out.print(result);
    }

    private static void quickSort(int low, int high, int[][] intervals) {
        if (low < high) {
            int restingPoint = partition(low, high, intervals);
            quickSort(low, restingPoint - 1, intervals);
            quickSort(restingPoint + 1, high, intervals);
        }
    }

    private static int partition(int low, int high, int[][] intervals) {
        int[] pivot = intervals[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (intervals[j][0] <= pivot[0]) {
                i++;
                swap(i, j, intervals);
            }
        }

        swap(i + 1, high, intervals);
        return i + 1;
    }

    private static void swap(int i, int j, int[][] intervals) {
        int[] temp = intervals[i];
        intervals[i] = intervals[j];
        intervals[j] = temp;
    }

    private static int[][] merge(int[][] intervals) {
        int n = intervals.length;
        Stack<int[]> stack = new Stack<>();
        stack.push(intervals[0]);
        mergeOverlappingInterval(intervals, 1, n, stack);
        int[][] result = new int[stack.size()][2];
        int i = stack.size() - 1;
        while(!stack.isEmpty()) {
            result[i] = stack.pop();
            i--;
        }
        return result;
    }

    private static void mergeOverlappingInterval(int[][] intervals, int index, int n, Stack stack) {
        if (!stack.isEmpty() && index < n) {
            int[] topInterval = (int[])stack.peek();
            int[] currentInterval = intervals[index];
            if (topInterval[1] >= currentInterval[0] ) {
                stack.pop();
                int[] newInterval = {topInterval[0], Math.max(topInterval[1],currentInterval[1])};
                stack.push(newInterval);
            } else {
                stack.push(currentInterval);
            }
            mergeOverlappingInterval(intervals, index + 1, n, stack);
        }
    }
}
