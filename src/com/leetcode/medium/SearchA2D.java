package com.leetcode.medium;

public class SearchA2D {
    public static void main(String a[]) {
        int[][] matrix = {{1,4,7,11,15}, {2,5,8,12,19}, {3,6,9,16,22}, {10,13,14,17,24}, {18,21,23,26,30}};
        System.out.println(searchMatrix(matrix, 5));
    }

    private static boolean searchMatrix(int[][] matrix, int target) {
        if (matrix.length == 0) {
            return false;
        }

        int i = matrix.length;
        int j = matrix[0].length;

        return isItemFound(i - 1, 0, matrix, target, j);
    }

    private static boolean isItemFound(int i, int j, int[][] matrix, int target, int noOfCols) {
        if (i >= 0 && j < noOfCols) {
            int restingItem = matrix[i][j];
            if (restingItem == target) {
                return true;
            }
            if (target < restingItem) {
                return isItemFound(i - 1, j, matrix, target, noOfCols);
            }

            return isItemFound(i, j + 1, matrix, target, noOfCols);
        }

        return false;
    }
}
