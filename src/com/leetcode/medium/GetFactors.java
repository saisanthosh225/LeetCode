package com.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

public class GetFactors {
    public static void main(String a[]) {
        System.out.println(getFactors(12));
        System.out.println(getFactorsDFS(12));
    }

    private static List<List<Integer>> getFactors(int n) {
        List<List<Integer>> result = new ArrayList<>();
        helper(2, 1, n, new ArrayList<>(), result);
        return result;
    }

    private static void helper(int first, int eachProduct, int n, List<Integer> single_factors, List<List<Integer>> result) {
        if (first > n || eachProduct > n) {
            return;
        }

        if (eachProduct == n) {
            result.add(new ArrayList<>(single_factors));
            return;
        }

        for (int i = first; i < n; i++) {
            if (i * eachProduct > n) {
                break;
            }
            if (n % i == 0) {
                single_factors.add(i);
                helper(i, i * eachProduct, n, single_factors, result);
                single_factors.remove(single_factors.size() - 1);
            }
        }
    }

    private static List<List<Integer>> getFactorsDFS(int n) {
        List<List<Integer>> result = new ArrayList<>();
        if (n <= 3) {
            return result;
        }
        List<Integer> factors = new ArrayList<>();
        dfs(2, n, factors, result);
        return  result;
    }

    private static void dfs(int current, int n, List<Integer> factors, List<List<Integer>> result) {
        for (int i = current; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                factors.add(i);
                factors.add(n / i);
                result.add(new ArrayList<>(factors));
                factors.remove(factors.size() - 1);
                dfs(i, n/i, factors, result);
                factors.remove(factors.size() - 1);
            }
        }
    }
}
