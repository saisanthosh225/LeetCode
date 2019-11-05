package com.leetcode.easy;

public class BestTimeToBuyAndSell {
	public static void main(String a[]) {
		int[] prices = {7,1,5,3,6,4};
		int[] prices1 = {10, 22, 5, 75, 65, 80};
		System.out.println(maxProfitOneTransaction(prices));
		System.out.println(maxProfitTwoTransactions(prices));
	}
	
	static int maxProfitOneTransaction(int[] prices) {
        if (prices.length == 0) {
            return 0;
        }
        int maxDiff = 0;
        int minElement = prices[0];
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minElement) {
                minElement = prices[i];
            } 
            int diff = prices[i] - minElement;
            if(diff > maxDiff) {
                maxDiff = diff;
            }
        }
        
        return maxDiff;
    }
	
	static int maxProfitTwoTransactions(int[] prices) {
		int n = prices.length;
        if (n == 0) {
            return 0;
        }
        int[] profit = new int[n];
        int maxElement = prices[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            if (prices[i] > maxElement) {
            	maxElement = prices[i];
            } 
            profit[i] = Math.max(profit[i + 1], maxElement - prices[i]);
        }
        
        int minElement = prices[0];
        for (int i = 1; i < n; i++) {
        	if (prices[i] < minElement) {
        		minElement = prices[i];
        	}
        	profit[i] = Math.max(profit[i-1], profit[i] + (prices[i]-minElement) ); 
        }
        return profit[n - 1];
    }
}
