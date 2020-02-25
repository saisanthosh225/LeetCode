package com.leetcode.amazon;

import java.util.ArrayList;
import java.util.List;

public class Solution
{
    // METHOD SIGNATURE BEGINS, THIS METHOD IS REQUIRED
    int minimumHours(int rows, int columns, List<List<Integer>> grid)
    {

        int counter = 0;

        while (checkIfOnes(rows, columns, grid)) {
            grid = getTempArray(rows, columns, grid);
            System.out.println(grid);
            counter++;
        }

        return counter;
    }
    // METHOD SIGNATURE ENDS

    List<List<Integer>> getTempArray(int rows, int columns, List<List<Integer>> grid) {
        List<List<Integer>> temp = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++ ) {
                if (grid.get(i).get(j) == 1) {
                    if (j - 1 > 0 && j - 1 < columns) {
                        temp.get(i).set(j - 1, 1);
                        temp.get(i).set(j, 1);
                    } if (j + 1 < columns) {
                        temp.get(i).set(j + 1, 1);
                        temp.get(i).set(j, 1);
                    } if (i - 1 > 0 && i - 1 < rows) {
                        temp.get(i - 1).set(j + 1, 1);
                        temp.get(i).set(j, 1);
                    } if (i + 1 > 0 && i + 1 < rows) {
                        temp.get(i + 1).set(j + 1, 1);
                        temp.get(i).set(j, 1);
                    }
                }
            }
        }
        return temp;
    }

    boolean checkIfOnes(int rows, int columns, List<List<Integer> > grid) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++ ) {
                if (grid.get(i).get(j) == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}
