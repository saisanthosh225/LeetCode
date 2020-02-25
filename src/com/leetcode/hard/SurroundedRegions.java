package com.leetcode.hard;

public class SurroundedRegions {
    public static void main(String a[]) {
        char[][] board = {{'X', 'X', 'X', 'X'}, {'X', 'O', 'O', 'X'}, {'X', 'X', 'O', 'X'}, {'X', 'O', 'X', 'X'}};
        solve(board);
    }

    private static void solve(char[][] board) {
        int m = board.length;
        if (m == 0 ||m == 1) {
            return;
        }
        int n = board[0].length;
        if (n == 0 || n == 1) {
            return;
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O') {
                    board[i][j] = '-';
                }
            }
        }

        for (int i = 0; i < m; i++) {
            if (board[i][0] == '-') {
                fill(board, i, 0, m, n, '-', 'O');
            }
        }

        for (int j = 0; j < n; j++) {
            if (board[0][j] == '-') {
                fill(board, 0, j, m, n, '-', 'O' );
            }
        }

        for (int i = 0; i < m; i++) {
            if (board[i][n - 1] == '-') {
                fill(board, i, n - 1, m, n,'-', 'O' );
            }
        }

        for (int j = 0; j < n; j++) {
            if (board[m - 1][j] == '-') {
                fill(board, m - 1, j, m, n, '-', 'O' );
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == '-') {
                    board[i][j] = 'X';
                }
            }
        }
    }

    private static void fill(char[][] board, int i, int j, int m, int n, char prevC, char newC) {
        if (i < 0 || i >= m || j < 0 || j>=n) {
            return;
        }

        if (board[i][j] != prevC) {
            return;
        }

        board[i][j] = newC;
        fill(board, i, j - 1, m, n, prevC, newC);
        fill(board, i - 1, j, m, n, prevC, newC);
        fill(board, i, j + 1, m, n, prevC, newC);
        fill(board, i + 1, j, m, n, prevC, newC);
    }
}
