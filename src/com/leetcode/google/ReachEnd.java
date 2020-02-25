package com.leetcode.google;

import java.util.HashSet;
import java.util.Set;

public class ReachEnd {
    private static int m;
    private static int n;
    private static boolean reached = false;

    public static void main(String a[]) {
        int[][] matrix = {{1, 2, 3, 4}, {8, 7, 6, 5}, {9, 10, 11, 12}};
        System.out.println(canReachEnd(matrix, 2));
    }

    private static boolean canReachEnd(int[][] grid, int limit) {

        if (grid == null) {

            return false;

        }

        m = grid.length;

        if (m == 0) {

            return false;

        }

        n = grid[0].length;

        if (n == 0) {

            return false;

        }


        Set<String> visited = new HashSet<>();

        return dfs(0, 0, grid, visited, grid[0][0], limit);

    }

// visited = 1

    private static boolean dfs(int i, int j, int[][] grid, Set<String> visited, int prev, int limit) {
        if (i < 0 || i >= m || j < 0 ||j >= n || grid[i][j] - prev > limit) {
            return false;
        }

        if (i == m - 1 && j == n - 1) {
            reached =  true;
        }

        if (!visited.contains(i + ":" + j) && !reached) {

            visited.add(i + ":" + j);

            dfs(i, j - 1, grid, visited, grid[i][j], limit);

            dfs(i, j + 1, grid, visited, grid[i][j], limit);

            dfs(i + 1, j, grid, visited, grid[i][j], limit);

            dfs(i - 1, j, grid, visited, grid[i][j], limit);
        }

        return reached;
    }
}
