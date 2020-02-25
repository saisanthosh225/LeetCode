package com.leetcode.easy;

public class MergeTwoSortedLinkedLists {
	public static void main(String a[]) {
		LinkedList<Integer> list1 = new LinkedList<Integer>();
		list1.insert(-9);
		list1.insert(3);
		
		LinkedList<Integer> list2 = new LinkedList<Integer>();
		list2.insert(5);
		list2.insert(7);
		
//		LinkedList<Integer> mergedList = mergeTwoSortedLinkedLists(list1, list2);
//
//		LinkedListIterator<Integer> iterator = new LinkedListIterator<Integer>(mergedList);
//		while(iterator.hasNext()) {
//			System.out.println(iterator.next());
//		}

		mergeTwoLists1(list1.head, list2.head);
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

	private static Node mergeTwoLists(Node<Integer> l1, Node<Integer> l2) {
		Node head = null;
		while (l1 != null && l2 != null) {
			if (l1.val <= l2.val) {
				Node currentNode = new Node(l1.val, null);
				if (head == null) {
					head = currentNode;
				} else {
					Node temp = head;
					while (temp.next != null) {
						temp = temp.next;
					}
					temp.next = currentNode;
				}
				l1 = l1.next;
			} else {
				Node currentNode = new Node(l2.val, null);
				if (head == null) {
					head = currentNode;
				} else {
					Node temp = head;
					while (temp.next != null) {
						temp = temp.next;
					}
					temp.next = currentNode;
				}
				l2 = l2.next;
			}
		}

		if (l1 != null) {
			if (head == null) {
				head = l1;
			} else {
				Node temp = head;
				while (temp.next != null) {
					temp = temp.next;
				}
				temp.next = l1;
			}
		}

		if (l2 != null) {
			if (head == null) {
				head = l2;
			} else {
				Node temp = head;
				while (temp.next != null) {
					temp = temp.next;
				}
				temp.next = l2;
			}
		}

		return head;
	}

	private static Node mergeTwoLists1(Node<Integer> l1, Node<Integer> l2) {
		// maintain an unchanging reference to node ahead of the return node.
		Node prehead = new Node();

		Node prev = prehead;
		while (l1 != null && l2 != null) {
			if (l1.val <= l2.val) {
				prev.next = l1;
				l1 = l1.next;
			} else {
				prev.next = l2;
				l2 = l2.next;
			}
			prev = prev.next;
		}

		// exactly one of l1 and l2 can be non-null at this point, so connect
		// the non-null list to the end of the merged list.
		prev.next = l1 == null ? l2 : l1;

		return prehead.next;
	}
}
