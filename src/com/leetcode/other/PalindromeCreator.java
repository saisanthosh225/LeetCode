package com.leetcode.other;

public class PalindromeCreator {
    public static void main(String [] arg) {
        String str = "agbdba";
        System.out.println(palindromeCreator(str));
    }

    private static String palindromeCreator(String str) {
        String palindrome = longestPalSubseq(str);
        if (str.length() == palindrome.length()) {
            return "palindrome";
        }

        if (str.length() - palindrome.length() < 3 && palindrome.length() > 2) {
            for (int i = 0; i < palindrome.length(); i++) {
                char current = palindrome.charAt(i);
                str = str.replace(Character.toString(current), "");
            }
            return str;
        }

        return "not possible";
    }

    /* Returns LCS X and Y */
    static String lcs(String a, String b) {
        int m = a.length();
        int n = b.length();
        char X[] = a.toCharArray();
        char Y[] = b.toCharArray();

        int L[][] = new int[m + 1][n + 1];

        /* Following steps build L[m+1][n+1] in bottom
    up fashion. Note that L[i][j] contains
    length of LCS of X[0..i-1] and Y[0..j-1] */
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 || j == 0) {
                    L[i][j] = 0;
                } else if (X[i - 1] == Y[j - 1]) {
                    L[i][j] = L[i - 1][j - 1] + 1;
                } else {
                    L[i][j] = Math.max(L[i - 1][j], L[i][j - 1]);
                }
            }
        }

        // Following code is used to print LCS
        int index = L[m][n];

        // Create a String length index+1 and
        // fill it with \0
        char[] lcs = new char[index + 1];

        // Start from the right-most-bottom-most
        // corner and one by one store characters
        // in lcs[]
        int i = m, j = n;
        while (i > 0 && j > 0) {
            // If current character in X[] and Y
            // are same, then current character
            // is part of LCS
            if (X[i - 1] == Y[j - 1]) {
                // Put current character in result
                lcs[index - 1] = X[i - 1];
                i--;
                j--;

                // reduce values of i, j and index
                index--;
            } // If not same, then find the larger of
            // two and go in the direction of larger
            // value
            else if (L[i - 1][j] > L[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        String ans = "";
        for (int x = 0; x < lcs.length - 1; x++) {
            ans += lcs[x];
        }
        return ans;
    }

    // Returns longest palindromic subsequence
// of str
    static String longestPalSubseq(String str) {
        // Find reverse of str
        String rev = str;
        rev = reverse(rev);

        // Return LCS of str and its reverse
        return lcs(str, rev);
    }

    static String reverse(String str) {
        String ans = "";
        // convert String to character array
        // by using toCharArray
        char[] try1 = str.toCharArray();

        for (int i = try1.length - 1; i >= 0; i--) {
            ans += try1[i];
        }
        return ans;
    }
}
