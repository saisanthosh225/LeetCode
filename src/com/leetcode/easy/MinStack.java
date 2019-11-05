package com.leetcode.easy;

public class MinStack {
	LinkedList<Integer> list;
	int min;
	
	public MinStack() {
		list = new LinkedList<Integer>();
	}
	
	public void push(int x) {
		list.insert(x);
	}
	
	public void pop() {
		list.remove(list.getTail().val);
	}
	
	public int top() {
		return list.getTail().val;
	}
	
	public int getMin() {
		min = Integer.MAX_VALUE;
		Node<Integer> temp = list.getHead();
		while(temp != null) {
			if ((int)temp.getVal() < min) {
				min = (int)temp.getVal();
			}
			temp = temp.getNext();
		}
		
		return min;
	}
	
	public static void main(String a[]) {
		MinStack minStack = new MinStack();
		minStack.push(-2);
		minStack.push(0);
		minStack.push(-3);
		System.out.println(minStack.getMin());
		minStack.pop();
		System.out.println(minStack.top());
		System.out.println(minStack.getMin());
	}
}
