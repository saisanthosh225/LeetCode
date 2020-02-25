package com.leetcode.easy;

import java.util.ArrayList;
import java.util.List;

public class PlusOne {
    public static void main(String a[]) {
        int[] nums = {1,2,2,1};
        System.out.println(plusOne(nums));
    }

    private static int[] plusOne(int[] digits) {
        int n = digits.length;
        if (n == 0) {
            return new int[0];
        }

        int carry = 0;
        List<Integer> list = new ArrayList<>();
        if (digits[n - 1] == 9) {
            list.add(0);
            carry = 1;
        } else {
            list.add(digits[n - 1] + 1);
        }
        for (int i = n - 2 ; i >= 0; i--) {
            if (digits[i] == 9) {
                if (carry == 1) {
                    list.add(0);
                } else {
                    list.add(digits[i]);
                    carry = 0;
                }
            } else {
                if (carry == 1) {
                    list.add(digits[i] + 1);
                    carry = 0;
                } else {
                    list.add(digits[i]);
                }
            }
        }

        if (carry == 1) {
            list.add(1);
        }

        int[] res = new int[list.size()];
        int j = 0;
        for (int i = list.size() - 1; i >= 0; i--) {
            res[j] = list.get(i);
            j++;
        }
        return res;
    }
}
