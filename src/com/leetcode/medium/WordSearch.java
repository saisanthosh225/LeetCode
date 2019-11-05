package com.leetcode.medium;

public class WordSearch {
    static int[][] positions;

    public static void main(String a[]) {
        char[][] board = {{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        System.out.println(exist(board, "ABCCED"));
    }

    private static boolean exist(char[][] board, String word) {
        if (word == null || word.length() == 0 || board.length == 0) {
            return false;
        }

        int rowLength = board.length;
        int colLength = board[0].length;
        positions = new int[rowLength][colLength];

        for (int i = 0; i < positions.length; i++) {
            for (int j = 0; j < positions[i].length; j++) {
                positions[i][j] = -1;
            }
        }

        return findIfWordExists(0, word, board);
    }

    private static boolean findIfWordExists(int index, String word, char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (charIsANeighbor(board, word, index, i, j)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean charIsANeighbor(char[][] board, String word, int index, int row, int col) {
        if (positions[row][col] != -1 || board[row][col] != word.charAt(index)) {
            return false;
        }
        if (index == word.length() - 1) {
            positions[row][col] = index;
            return true;
        }
        positions[row][col] = index;
        if (row + 1 < board.length && charIsANeighbor(board, word, index + 1, row + 1, col)) {
            return true;
        } else if (row + 1 < board.length && col + 1 < board[row + 1].length &&
                charIsANeighbor(board, word, index + 1, row + 1, col + 1)) {
            return true;
        } else if (row + 1 < board.length && col - 1 > 0 && charIsANeighbor(board, word, index + 1, row + 1, col - 1)) {
            return true;
        } else if (row - 1 > 0 && charIsANeighbor(board, word, index + 1, row - 1, col)) {
            return true;
        } else if (row - 1 > 0 && col + 1 < board[row - 1].length && charIsANeighbor(board, word, index + 1, row - 1, col + 1)) {
            return true;
        } else if (row - 1 > 0 && col - 1 > 0 && charIsANeighbor(board, word, index + 1, row - 1, col - 1)) {
            return true;
        } else if (col - 1 > 0 && charIsANeighbor(board, word, index + 1, row, col - 1)) {
            return true;
        } else if (col + 1 < board[row].length && charIsANeighbor(board, word, index + 1, row, col + 1)) {
            return true;
        }
        return true;
    }
}
