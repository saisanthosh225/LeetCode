package com.leetcode.easy;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

public class FirstNonOccurence {
	public static void main(String a[]) {
		System.out.println(firstUniqChar("cc"));
	}

	static int firstUniqChar(String s) {
        HashMap<Character, Integer> map = new HashMap<Character, Integer>();
        List<Character> list = new ArrayList<Character>();
        if (s.length() == 1) {
            return 0;
        }
        
        for (int i = 0 ; i < s.length() - 1; i++) {
            if (!map.containsKey(s.charAt(i))) {
                list.add(s.charAt(i));
                map.put(s.charAt(i), i);
            } else {
                list.remove(new Character(s.charAt(i)));
            }
        }
        
        if (list.size() == 0) {
            return -1;
        }
        return s.indexOf(list.get(0));
    }
}
