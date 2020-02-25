package com.leetcode.easy;

import java.util.LinkedList;
import java.util.Queue;

class Orange {
    int r, c, layer;

    public Orange(int r, int c, int layer) {
        this.r = r;
        this.c = c;
        this.layer = layer;
    }
}

class RottingOranges {
    public static void main(String a[]) {
        int[][] grid = {{2,1,1},{1,1,0},{0,1,1}};
        orangesRotting(grid);
    }

    private static int orangesRotting(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int[] x = {0, 0, -1, 1};
        int[] y = {-1, 1, 0, 0};

        Queue<Orange> queue = new LinkedList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    queue.add(new Orange(i, j, 0));
                }
            }
        }

        int max = 0;

        while (!queue.isEmpty()) {
            Orange current = queue.poll();

            max = Math.max(max, current.layer);

            for (int i = 0; i < x.length; i++) {
                int row = current.r + x[i];
                int col = current.c + y[i];

                if (isValidCell(grid, row, col) && grid[row][col] == 1) {
                    queue.add(new Orange(row, col, current.layer + 1));
                    grid[row][col] = 2;
                }
            }
        }

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    return - 1;
                }
            }
        }

        return max;
    }

    private static boolean isValidCell(int[][] grid, int i , int j){
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length) {
            return  false;
        }
        return true;
    }
}