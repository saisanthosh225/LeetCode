package com.leetcode.easy;

public class MergeTwoSortedLinkedLists {
	public static void main(String a[]) {
		LinkedList<Integer> list1 = new LinkedList<Integer>();
		list1.insert(1);
		list1.insert(2);
		list1.insert(4);
		
		LinkedList<Integer> list2 = new LinkedList<Integer>();
		list2.insert(1);
		list2.insert(3);
		list2.insert(4);
		list1.insert(5);
		
		LinkedList<Integer> mergedList = mergeTwoSortedLinkedLists(list1, list2);
		
		LinkedListIterator<Integer> iterator = new LinkedListIterator<Integer>(mergedList);
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	}
	
	static LinkedList<Integer> mergeTwoSortedLinkedLists(LinkedList<Integer> list1, LinkedList<Integer> list2) {
		LinkedList<Integer> mergedList = new LinkedList<Integer>();
		
		Node<Integer> list1Current = list1.getHead();
		Node<Integer> list2Current = list2.getHead();
		while(list1Current != null && list2Current != null) {
			if (list1Current.getVal() < list2Current.getVal()) {
				mergedList.insert(list1Current.getVal());
				list1Current = list1Current.getNext();
			} else {
				mergedList.insert(list2Current.getVal());
				list2Current = list2Current.getNext();
			}
		}
		
		Node<Integer> remainingNodes = new Node<Integer>();
		if (list1Current == null && list2Current != null) {
			remainingNodes = list2Current;
		} else if (list1Current != null && list2Current == null) {
			remainingNodes = list1Current;
		}
		
		while(remainingNodes != null) {
			mergedList.insert(remainingNodes.getVal());
			remainingNodes = remainingNodes.getNext();
		}
		
		return mergedList;
	}
}
