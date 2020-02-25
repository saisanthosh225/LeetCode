package com.leetcode.hard;

import java.util.HashMap;
import java.util.Map;

public class FourSum {
    public static void main(String a[]) {
        int[] A = {1, 2};
        int[] B = {-2, -1};
        int[] C = {-1, 2};
        int[] D = {0, 2};
        System.out.println(fourSumCount(A, B, C, D));
    }

    private static int fourSumCount(int[] A, int[] B, int[] C, int[] D) {
        if (A.length == 0) {
            return 0;
        }
        int n = A.length;
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i < A.length; i++) {
            for(int j=0; j < B.length; j++) {
                int key = A[i] + B[j];
                if (!map.containsKey(key)) {
                    map.put(key, 1);
                }
                else {
                    map.put(key, map.get(key)+1);
                }
            }
        }
        int count = 0;
        for(int i=0; i < C.length; i++) {
            for(int j=0; j < D.length; j++) {
                int key = -(C[i] + D[j]);
                if (map.containsKey(key)) {
                    count += map.get(key);
                }
            }
        }
        return count;
    }
}
