package com.leetcode.medium;

public class CoinGame {
    public static void main(String a[]) {
        int[] coins = {2};
        System.out.println(coinChange(coins, 3));
    }

    private static int coinChange(int[] coins, int amount) {
        if (coins.length == 0 || coins.length == 1 && coins[0] < amount) {
            return -1;
        }

        int[] minCoins = new int[amount + 1];
        for (int coin : coins) {
            for (int i = 1; i < minCoins.length; i++) {
                if (i >= coin ) {
                    if (minCoins[i] == 0) {
                        minCoins[i] =  i;
                    } else {
                        minCoins[i] = Math.min(minCoins[i - coin] + 1, minCoins[i]);
                    }
                }
            }
        }

        if (minCoins[amount] == 0) {
            return -1;
        }
        return minCoins[amount];
    }
}
