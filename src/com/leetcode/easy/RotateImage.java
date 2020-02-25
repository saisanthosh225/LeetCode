package com.leetcode.easy;

public class RotateImage {
    public static void main(String a[]) {
        int[][] matrix = {{1,2,3},{4,5,6},{7,8,9}};
        rotate(matrix);
    }

    private static void rotate(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return;
        }

        int low = 0;
        int high = matrix.length - 1;

        while (low < high) {
            int length = high - low;
            for (int i = 0; i < length; i++) {
                swap(matrix, low + i, high, low, low + i);
                swap(matrix, high, high - i, low, low + i);
                swap(matrix, high - i, low, low, low + i);
            }
            low++;
            high--;
        }
    }

    private static void swap(int[][] matrix, int i, int j, int k, int l) {
        int temp = matrix[k][l];
        matrix[k][l] = matrix[i][j];
        matrix[i][j] = temp;
    }
}
