package com.leetcode.hard;

public class GameOfLife {
    public static void main(String a[]) {
        int[][] matrix = {{0, 1, 0}, {0, 0, 1}, {1, 1, 1}, {0, 0, 0}};
        //gameOfLife(matrix);
        gameOfLifeConstantSpace(matrix);
    }

    private static void gameOfLife(int[][] board) {
        int m = board.length;
        if (m == 0 ) {
            return;
        }

        int n = board[0].length;
        if (n == 0) {
            return;
        }

        int[][] temp = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                temp[i][j] = board[i][j];
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int count = 0;
                if (i - 1 >= 0 && j - 1 >= 0 && temp[i - 1][j - 1] == 1) {
                    count++;
                }

                if (i - 1 >= 0 && temp[i - 1][j] == 1) {
                    count++;
                }

                if (i - 1 >= 0 && j + 1 < n && temp[i - 1][j + 1] == 1) {
                    count++;
                }

                if (j + 1 < n && temp[i][j + 1] == 1) {
                    count++;
                }

                if (i + 1 < m && j + 1 < n && temp[i + 1][j + 1] == 1) {
                    count++;
                }

                if (i + 1 < m && temp[i + 1][j] == 1) {
                    count++;
                }

                if (i + 1 < m && j - 1 >= 0 && temp[i + 1][j - 1] == 1) {
                    count++;
                }

                if (j - 1 >= 0 && temp[i][j - 1] == 1) {
                    count++;
                }

                if (count < 2) {
                    board[i][j] = 0;
                } else if ((count == 2 || count == 3) && temp[i][j] == 1) {
                    board[i][j] = 1;
                } else if (count > 3) {
                    board[i][j] = 0;
                } else if (count == 3 && temp[i][j] == 0) {
                    board[i][j] = 1;
                }
            }
        }
    }

    private static void gameOfLifeConstantSpace(int[][] board) {
        int m = board.length;
        if (m == 0 ) {
            return;
        }

        int n = board[0].length;
        if (n == 0) {
            return;
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int count = 0;
                if (i - 1 >= 0 && j - 1 >= 0 && (board[i - 1][j - 1] == 1  || board[i - 1][j - 1] == -1)) {
                    count++;
                }

                if (i - 1 >= 0 && (board[i - 1][j] == 1 || board[i - 1][j] == -1)) {
                    count++;
                }

                if (i - 1 >= 0 && j + 1 < n && (board[i - 1][j + 1] == 1 || board[i - 1][j + 1] == -1)) {
                    count++;
                }

                if (j + 1 < n && (board[i][j + 1] == 1 || board[i][j + 1] == -1)) {
                    count++;
                }

                if (i + 1 < m && j + 1 < n && (board[i + 1][j + 1] == 1 || board[i + 1][j + 1] == -1)) {
                    count++;
                }

                if (i + 1 < m && (board[i + 1][j] == 1 || board[i + 1][j] == -1)) {
                    count++;
                }

                if (i + 1 < m && j - 1 >= 0 && (board[i + 1][j - 1] == 1 || board[i + 1][j - 1] == -1)) {
                    count++;
                }

                if (j - 1 >= 0 && (board[i][j - 1] == 1 || board[i][j - 1] == -1)) {
                    count++;
                }

                if (count < 2 && board[i][j] == 1) {
                    board[i][j] = -1;
                } else if ((count == 2 || count == 3) && board[i][j] == 1) {
                    board[i][j] = 1;
                } else if (count > 3 && board[i][j] == 1) {
                    board[i][j] = -1;
                } else if (count == 3 && board[i][j] == 0) {
                    board[i][j] = 2;
                }
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == -1) {
                    board[i][j] = 0;
                } else if (board[i][j] == 2) {
                    board[i][j] = 1;
                }
            }
        }
    }
}
