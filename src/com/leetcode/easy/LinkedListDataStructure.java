package com.leetcode.easy;

import java.util.Iterator;

class Node<T> {
	T val;
	Node<T> next;
	
	Node() {
		
	}
	
	Node(T val, Node<T> next) {
		this.val = val;
		this.next = next;
	}

	public T getVal() {
		return val;
	}

	public void setVal(T val) {
		this.val = val;
	}

	public Node<T> getNext() {
		return next;
	}

	public void setNext(Node<T> next) {
		this.next = next;
	}
}

class LinkedList<T> implements Iterable<T> {
	Node<T> head;
	Node<T> tail;
	
	void insert(T val) {
		Node<T> node = new Node<T>(val, null);
		if (head == null) {
			head = node;
			tail = node;
		} else {
			tail.setNext(node);
			tail = node;
		}
	}
	
	void remove(T val) {
		Node<T> temp = head;
		Node<T> prev = null;
		if (head.getVal() == val) {
			head = head.getNext();
			tail = head;
			return;
		}
		while (temp != null) {
			if (temp.getVal() == val) {
				 prev.next = temp.getNext();
				 if (tail.getVal() == val) {
					 tail = prev;
				 }
				 temp = temp.getNext();
				 return;
			} else {
				prev = temp;
				temp = temp.getNext();
			}
		}
	}
	
	void reverse() {
		Node<T> current = head;
		Node<T> prev = null;
		Node<T> next = null;
		if (size() == 1) {
			return;
		}
		
		while(current != null) {
			next = current.getNext();
			current.next = prev;
			prev = current;
			current = next;
		}
		
		head = prev;
	}
	
	void recursiveReverse(Node<T> current, Node<T> prev) {
		if (current == null) {
			return;
		}
		
		Node<T> next = current.next;
		current.next = prev;
		prev = current;
		head = prev;
		recursiveReverse(next, prev);
	}
	
	int size() {
		int count = 0;
		Node<T> tempHead = head;
		while (tempHead != null) {
			count++;
			tempHead = tempHead.getNext();
		}
		
		return count;
	}
	
	public Node<T> getHead() {
		return head;
	}

	public Node<T> getTail() {
		return tail;
	}

	public Iterator<T> iterator() {
		return new LinkedListIterator<T>(this);
	}
}

class LinkedListIterator<T> implements Iterator<T> {
	Node<T> current;
	
	
	public LinkedListIterator(LinkedList<T> list) {
		current = list.getHead();
	}
	
	public boolean hasNext() {
		return current != null;
	}
	
	public T next() {
		T data = current.getVal();
		current = current.getNext();
		return data;
	}
}

public class LinkedListDataStructure {
	public static void main(String a[]) {
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.insert(5);
		list.insert(7);
		list.insert(8);
		list.insert(9);
		list.insert(10);
		
		//size of linked list
		System.out.println("Initial size ---> " + list.size());
		
		//remove a node from linked list
		list.remove(8);
		System.out.println("After Remove --->" + list.size());
		
		list.insert(8);
		
		// remove nth Node from the end.
		int nodeToRemoveFromEnd = 3;
		int nodeToRemoveFromStart = list.size() - nodeToRemoveFromEnd;
		int count = 0; 
		LinkedListIterator<Integer> iterator2 = new LinkedListIterator<Integer>(list);
		while(iterator2.hasNext()) {
			if (count == nodeToRemoveFromStart ) {
				list.remove(iterator2.next());
			}
			count++;
			iterator2.next();
		}
		
		list.insert(9);
		
		// reverse linked list
		list.reverse();
		list.recursiveReverse(list.getHead(), null);
		
		//Iterator to iterate over the linked list.
		LinkedListIterator<Integer> iterator = new LinkedListIterator<Integer>(list);
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	}
}
