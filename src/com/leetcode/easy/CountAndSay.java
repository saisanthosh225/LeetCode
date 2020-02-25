package com.leetcode.easy;

public class CountAndSay {
	public static void main(String a[]) {
		System.out.println(countAndSay(4));
	}
	
	static String countAndSay(int n) {
		 if (n == 1) {
	            return "1";
	        } else if (n == 2) {
	            return "11";
	        }
	        
	        String str = "11";
	        String result = "";
	        for (int i = 3; i <= n; i++) {
	        	result = "";
	            str = str + '$';
	            int count = 1;
	            
	            char []arr = str.toCharArray(); 
	            for (int j = 0; j < arr.length - 1; j++) {
	                if (arr[j] != arr[j + 1]) {
	                    result = result + count;
	                    result = result + arr[j];
	                    count = 1;
	                } else {
	                    count++;
	                }
	            }
	            
	            str = result;
	        }
	        
	        return result;
	}
}
