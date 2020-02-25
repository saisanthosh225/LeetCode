package com.leetcode.medium;

import java.util.LinkedList;
import java.util.Queue;

public class NoOfIslands {
    static class Position {
        int row;
        int col;

        Position(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
    public static void main(String[] args) {
        char[][] grid = {{'1', '1', '1'}, {'0', '1', '0'}, {'1', '0', '0'}, {'1', '0', '1'}};
        System.out.println(numIslands1(grid));
    }

    private static int numIslands1(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int nr = grid.length;
        int nc = grid[0].length;
        int num_islands = 0;

        for (int r = 0; r < nr; ++r) {
            for (int c = 0; c < nc; ++c) {
                if (grid[r][c] == '1') {
                    ++num_islands;
                    grid[r][c] = '0'; // mark as visited
                    Queue<Position> neighbors = new LinkedList<>();
                    neighbors.add(new Position(r, c));
                    while (!neighbors.isEmpty()) {
                        Position pos = neighbors.remove();
                        int row = pos.row;
                        int col = pos.col;
                        if (row - 1 >= 0 && grid[row-1][col] == '1') {
                            neighbors.add(new Position(row - 1, col));
                            grid[row-1][col] = '0';
                        }
                        if (row + 1 < nr && grid[row+1][col] == '1') {
                            neighbors.add(new Position(row + 1, col));
                            grid[row+1][col] = '0';
                        }
                        if (col - 1 >= 0 && grid[row][col-1] == '1') {
                            neighbors.add(new Position(row, col - 1));
                            grid[row][col-1] = '0';
                        }
                        if (col + 1 < nc && grid[row][col+1] == '1') {
                            neighbors.add(new Position(row, col + 1));
                            grid[row][col+1] = '0';
                        }
                    }
                }
            }
        }

        return num_islands;
    }
}
