package com.leetcode.easy;

public class IsPalindrome {
    public static void main(String a[]) {
        LinkedList linkedList = new LinkedList();
        linkedList.insert(1);
        linkedList.insert(2);
//        linkedList.insert(3);
        linkedList.insert(2);
        linkedList.insert(1);
        System.out.print(isPalindrome(linkedList.head));
    }

    private static boolean isPalindrome(Node head) {
        if (head == null) {
            return false;
        }
        int length = 0;
        Node temp = head;
        while (temp != null){
            length++;
            temp = temp.next;
        }

        int mid = length / 2;
        int counter = 0;
        Node firstHalf = null;
        Node secondHalf = null;
        Node prev = null;
        Node temp1 = head;
        while (temp1 != null) {
            if (counter < mid) {
                if (firstHalf == null) {
                    firstHalf = new Node(temp1.val, null);
                } else {
                    Node firstNodeTemp = firstHalf;
                    while (firstNodeTemp.next != null) {
                        firstNodeTemp = firstNodeTemp.next;
                    }
                    firstNodeTemp.next = new Node(temp1.val, null);
                }
                temp1 = temp1.next;
            } else {
                Node next = temp1.next;
                temp1.next = prev;
                prev = temp1;
                secondHalf = prev;
                temp1 = next;
            }
            counter++;
        }

        while (firstHalf != null && secondHalf != null) {
            if (firstHalf.val != secondHalf.val) {
                return false;
            }
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }

        return true;
    }
}
