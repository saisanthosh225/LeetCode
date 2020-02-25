package com.leetcode.hard;

public class LongestIncreasingPath {
    private static final int[][] dirs = {{9,9,4},{6,6,8},{2,1,1}};
    private static int m, n;

    public static void main(String a[]) {
        System.out.println(longestIncreasingPath(dirs));
    }

    private static int longestIncreasingPath(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return 0;
        m = matrix.length; n = matrix[0].length;
        int[][] cache = new int[m][n];
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (cache[i][j] == 0) {
                    dfs(matrix, i, j, cache, Integer.MIN_VALUE);
                    ans = Math.max(ans, cache[i][j]);
                }
            }
        }
        return ans;
    }

    private static int dfs(int[][] matrix, int i , int j, int[][] cache, int prev) {
        if (i < 0 || i >= m || j < 0 || j >= n || matrix[i][j] <= prev) {
            return 0;
        }

        if (cache[i][j] != 0) {
            return cache[i][j];
        }

        int left = dfs(matrix, i, j - 1, cache, matrix[i][j]);
        int right = dfs(matrix, i, j + 1, cache, matrix[i][j]);
        int top = dfs(matrix, i - 1, j, cache, matrix[i][j]);
        int down = dfs(matrix, i + 1, j, cache, matrix[i][j]);

        cache[i][j] =  Math.max(left, Math.max(right, Math.max(top, down))) + 1;
        return cache[i][j];
    }
}
