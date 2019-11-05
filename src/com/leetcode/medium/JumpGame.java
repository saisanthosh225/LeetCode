package com.leetcode.medium;

public class JumpGame {
    public static void main(String a[]) {
        int[] nums = {3,2,1,0,4};
        System.out.println(canJump(nums));
        System.out.println(canJump1(nums));
    }

    private static boolean canJump(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return false;
        }

        if (n == 1) {
            return true;
        }

        if (nums[0] == 0) {
            return false;
        }

        int[] noOfJumps = new int[n];
        int[] jumpPath = new int[n];
        jumpPath[0] = -1;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                int distanceBetweeniAndj = i - j;
                if (nums[j] >= distanceBetweeniAndj) {
                    int minNumOfJumpstoI = noOfJumps[j] + noOfJumps[i];
                    if (noOfJumps[i] == 0) {
                        noOfJumps[i] = noOfJumps[j] + 1;
                        jumpPath[i] = j;
                    } else if (minNumOfJumpstoI < noOfJumps[i]) {
                        noOfJumps[i] = minNumOfJumpstoI;
                        jumpPath[i] = j;
                    }
                }
            }
        }

        for (int i = 1; i < n; i++) {
            if (noOfJumps[i] == 0) {
                return false;
            }
        }

        return true;
    }

    private static boolean canJump1(int[] nums) {
        if (nums.length <= 1)
        {
            return true;
        }

        boolean array[] = new boolean[nums.length];

        int minJump = 1;

        for (int i = nums.length - 2; i >= 0; i--)
        {
            if (nums[i] >= minJump)
            {
                array[i] = true;
                minJump = 1;
            }
            else
            {
                minJump++;
                array[i] = false;
            }
        }

        return array[0];
    }
}
