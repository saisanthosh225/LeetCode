package com.leetcode.hard;

import java.util.ArrayList;
import java.util.List;

public class InsertInterval {
    public static void main(String a[]) {
        int[][] intervals = {{1,2},{3,5},{6,7},{8,10},{12,16}};
        int[] newInterval = {4,8};
        System.out.println(insert(intervals, newInterval));
    }

    private static int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> list = new ArrayList<>();
        for (int i = 0; i < intervals.length; i++) {
            int[] temp = new int[2];
            if (newInterval[0] > intervals[i][1]) {
                temp[0] = intervals[i][0];
                temp[1] = intervals[i][1];
                list.add(temp);
            } else if (newInterval[1] < intervals[i][0]) {
                list.add(newInterval);
                temp[0] = intervals[i][0];
                temp[1] = intervals[i][1];
                newInterval = temp;
            } else if (newInterval[0] <= intervals[i][1] && newInterval[1] >= intervals[i][0]) {
                newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
                newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            }
        }
        list.add(newInterval);
        int[][] res = new int[list.size()][2];
        return list.toArray(res);
    }
}
