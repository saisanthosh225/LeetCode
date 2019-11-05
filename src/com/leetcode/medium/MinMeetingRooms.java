package com.leetcode.medium;

import java.util.PriorityQueue;
import java.util.Stack;

public class MinMeetingRooms {
    public static void main(String a[]) {
        int[][] intervals = {{0,4}, {8,9}, {8,9}};
        System.out.println(minMeetingRooms(intervals));
    }

    private static int minMeetingRooms(int[][] intervals) {
        int n = intervals.length;
        if (n == 0) {
            return 0;
        }

        quickSort(0, n -1, intervals);
        return getMinRooms(intervals, n);
    }

    private static void quickSort(int low, int high, int[][] intervals) {
        if (low < high) {
            int restingPoint = partition(low, high, intervals);
            quickSort(low, restingPoint - 1, intervals);
            quickSort(restingPoint + 1, high, intervals);
        }
    }

    private static int partition(int low, int high, int[][] intervals) {
        int pivot = intervals[high][0];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (intervals[j][0] <= pivot) {
                i++;
                swap(i, j, intervals);
            }
        }

        swap(i + 1, high, intervals);
        return i + 1;
    }

    private static void swap(int i, int j , int[][] intervals) {
        int[] temp = intervals[i];
        intervals[i] = intervals[j];
        intervals[j] = temp;
    }

    private static int getMinRooms(int[][] intervals, int n) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        queue.offer(intervals[0][1]);
        for (int i = 1; i < n; i++) {
            int earliestEndTime = queue.peek();
            if (intervals[i][0] >= earliestEndTime) {
                queue.poll();
                queue.offer(intervals[i][1]);
            } else {
                queue.offer(intervals[i][1]);
            }
        }

        return queue.size();
    }
}
