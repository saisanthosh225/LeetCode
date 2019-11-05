package com.leetcode.medium;

import java.util.Arrays;

public class CoinChange {
    public static void main(String a[]) {
        int[] coins = {186, 419, 83, 408};
        System.out.println(coinChange(coins, 6249));
    }

    private static int coinChange(int[] coins, int amount) {
        if (coins.length == 0 || amount == 0) {
            return -1;
        }
        if (coins.length == 1 && amount > coins[0]) {
            return -1;
        }

        int[] coinsNeeded = new int[amount + 1];
        for (int i = 0; i < coins.length; i++) {
            for (int j = 0; j < coinsNeeded.length; j++) {
                if (j >= coins[i]) {
                    if (coinsNeeded[i] == 0) {
                        coinsNeeded[j] = coinsNeeded[j - coins[i]] + 1;
                    } else {
                        coinsNeeded[j] = Math.min(coinsNeeded[j - coins[i]] + 1, coinsNeeded[j]);
                    }

                }
            }
        }

        if (coinsNeeded[amount] == 0) {
            return -1;
        }

        return coinsNeeded[amount];
    }
}
