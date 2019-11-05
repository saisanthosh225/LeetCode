package com.leetcode.easy;
import java.util.HashSet;

public class ValidSudoku {
	public static void main(String[] a) {
		char[][] board = {
				{'5','3','.','.','7','.','.','.','.'},
				{'6','.','.','1','9','5','.','.','.'},
				{'.','9','8','.','.','.','.','6','.'},
				{'8','.','.','.','6','.','.','.','3'},
				{'4','.','.','8','.','3','.','.','1'},
				{'7','.','.','.','2','.','.','.','6'},
				{'.','6','.','.','.','.','2','8','.'},
				{'.','.','.','4','1','9','.','.','5'},
				{'.','.','.','.','8','.','.','7','9'}
		};
		System.out.println(isValidSudoku(board));
	}
	
	 public static boolean isValidSudoku(char[][] board) {
	        if (board.length == 0) {
	            return true;
	        }
	        
	        if (board == null || board.length !=9 || board[0].length != 9) {
	            return false;
	        }
	        
	        for (int i = 0; i < 9; i++) {
	            for(int j = 0; j < 9; j++) {
	               if (!isValid(board, i, j)) {
	                   return false;
	               } 
	            }
	        }
	        
	        return true;
	    }
	    
	    static boolean isValid(char[][] board, int row, int col) {
	        return notInRow(board, row) && notInCol(board, col) && notInBox(board, row - row%3, col - col%3);
	    }
	    
	    static boolean notInRow(char[][] board, int row) {
	    	HashSet<Character> set = new HashSet<Character>();
	        for (int i = 0; i < 9; i ++) {
	            Character character = board[row][i];
	            if (set.contains(character)) {
	                return false;
	            }
	            
	            if(character != '.') {
	                set.add(character);
	            }
	        }
	        
	        return true;
	    }
	    
	    static boolean notInCol(char[][] board, int col) {
	    	HashSet<Character> set = new HashSet<Character>();
	        for (int i = 0; i < 9; i ++) {
	            Character character = board[i][col];
	            if (set.contains(character)) {
	                return false;
	            }
	            
	            if(character != '.') {
	                set.add(character);
	            }
	        }
	        
	        return true;
	    }
	    
	    static boolean notInBox(char[][] board, int startRow, int startCol) {
	    	HashSet<Character> set = new HashSet<Character>();
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                Character character = board[i + startRow][j + startCol];
	                if (set.contains(character)) {
	                    return false;
	                }
	                
	                if (character != '.') {
	                    set.add(character);
	                }
	            }
	        }
	        
	        return true;
	    }

}
