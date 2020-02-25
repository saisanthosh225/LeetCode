package com.leetcode.easy;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class ValidParenthesis {
    public static void main(String a[]) {
        System.out.println(isValid("()[]{}"));
    }

    private static boolean isValid(String s) {
        if (s == null || s.length() == 0) {
            return true;
        }

        Map<Character, Character> map = new HashMap<>();
        map.put('(', ')');
        map.put('{', '}');
        map.put('[', ']');
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (map.containsKey(current)) {
                stack.push(current);
            } else if (!stack.isEmpty() && map.get(stack.peek()) == current) {
                stack.pop();
            } else {
                return false;
            }
        }

        return stack.isEmpty();
    }
}
