package com.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

public class GenerateParenthesis {
    public static void main(String a[]) {
        System.out.println(generateParenthesis(3));
    }

    private static List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        if (n == 0) {
            return result;
        }

        char[] str = new char[2 * n];
        return getParenthesisSet(n, str, 0, 0, 0, result);
    }

    private static List<String> getParenthesisSet(int n, char[] str, int pos, int openSpots,
                                           int closedSpots, List<String> result) {
        if (closedSpots == n) {
            result.add(new String(str));
            return result;
        }
        if (openSpots > closedSpots) {
            str[pos] = ')';
            getParenthesisSet(n, str, pos + 1,  openSpots, closedSpots + 1, result);
        }

        if (openSpots < n) {
            str[pos] = '(';
            getParenthesisSet(n, str, pos + 1, openSpots + 1, closedSpots, result);
        }

        return result;
    }
}
