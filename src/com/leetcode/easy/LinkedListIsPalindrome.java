package com.leetcode.easy;

public class LinkedListIsPalindrome {
	public static void main(String a[]) {
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.insert(1);
		list.insert(1);
		list.insert(2);
		list.insert(1);
		
		System.out.println(isPalindrome(list));
	}
	
	static boolean isPalindrome(LinkedList<Integer> list) {
		Node<Integer> initialHead = list.getHead();
		
		list.reverse();
		Node<Integer> newHead = list.getHead();
		
		while(initialHead != null) {
			if (initialHead.getVal() != newHead.getVal()) {
				return false;
			}
			
			initialHead = initialHead.getNext();
			newHead = newHead.getNext();
		}
		
		return true;
	}
}
