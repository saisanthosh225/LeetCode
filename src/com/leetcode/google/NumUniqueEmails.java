package com.leetcode.google;

import java.util.HashMap;
import java.util.Map;

public class NumUniqueEmails {
    public static void main(String a[]) {
        String[] emails = {"test.email+alex@leetcode.com","test.email.leet+alex@code.com"};
        System.out.println(numUniqueEmails(emails));
    }

    private static int numUniqueEmails(String[] emails) {
        int n = emails.length;
        Map<String, String> emailMap = new HashMap<>();
        int count = 0;
        for (int i = 0; i < n; i++) {
            String[] emailArr = emails[i].split("@");
            String[] localNameArr = emailArr[0].split("\\+");
            String validLocalName = "";
            if (localNameArr.length > 0) {
                validLocalName = getValidLocalName(localNameArr);
            } else {
                validLocalName = getValidLocalName(emailArr);
            }
            String email = validLocalName + "@" +emailArr[1];
            if (!emailMap.containsKey(email)) {
                count++;
                emailMap.put(email, email);
            }
        }
        return count;
    }

    private static String getValidLocalName(String[] nameArr) {
        StringBuilder validLocalName = new StringBuilder("");
        String[] validLocalNameArr = nameArr[0].split("\\.");
        if (validLocalNameArr.length > 0) {
            for (int j = 0; j < validLocalNameArr.length; j++) {
                validLocalName.append(validLocalNameArr[j]);
            }
        } else {
            validLocalName.append(nameArr[0]);
        }

        return validLocalName.toString();
    }
}
