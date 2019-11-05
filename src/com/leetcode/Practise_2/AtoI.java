package com.leetcode.microsoft;

public class AtoI {
    public static void main(String a[]) {
        System.out.println(aToI("    -42"));
    }

    private static int aToI(String str) {
        double number = 0;
        if (str == null) {
            return 0;
        }
        str = str.trim();
        if (str.length() == 0) {
            return 0;
        }

        char[] strArray = str.toCharArray();
        boolean isNegative = false;
        int start = 0;
        char firstChar = strArray[0];
        if (firstChar == '-') {
            isNegative = true;
            start = 1;
        } else if (firstChar == '+') {
            start = 1;
        } else if (Character.getNumericValue(firstChar) >= 10) {
            return 0;
        }

        for (int i = start; i < strArray.length; i++) {
            if ((Character.getNumericValue(strArray[i]) >= 0 && Character.getNumericValue(strArray[i]) <= 9)) {
                number = number * 10 + Character.getNumericValue(strArray[i]);
            } else {
                break;
            }
        }

        if (isNegative) {
            number = -number;
            if (number < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
        } else {
            if (number > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
        }
        return (int) number;
    }

    private static int getNumber(char[] strArray, int index, boolean isPositive) {
        Integer result = 0;
        int counter = 0;
        for (int i = strArray.length - 1; i >= 0; i--) {
            result = result + Character.getNumericValue(strArray[i]) * (int) Math.pow(10, counter);
            if (isPositive) {
                if (result > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }
            } else {
                int temp = result;
                result = result - 2 * temp;
                if (result < Integer.MIN_VALUE) {
                    return Integer.MIN_VALUE;
                }
                result = result + 2 * temp;
            }
            counter++;
        }

        if (!isPositive) {
            result = result - 2 * result;
        }
        return result;
    }
}
