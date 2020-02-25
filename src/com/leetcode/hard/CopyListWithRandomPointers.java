package com.leetcode.hard;

import java.util.HashMap;
import java.util.Map;

public class CopyListWithRandomPointers {
    static class Node {
        int val;
        Node next;
        Node random;

        Node(int x) {
            this.val = x;
            this.random = null;
            this.next = null;
        }
    }

    public static void main(String a[]) {
        Node node1 = new Node(7);
        node1.next = new Node(13);
        node1.next.next = new Node(11);
        node1.next.next.next = new Node(10);
        node1.next.next.next.next = new Node(1);
        System.out.println(copyRandomListConstantSpace(node1));
    }

    private static Node copyRandomList(Node head) {
        Node result = null;
        if (head == null) {
            return head;
        }
        Map<Node, Node> map = new HashMap<>();
        Node current = head;
        while (current != null) {
            Node temp = new Node(current.val);
            map.put(current, temp);
            current = current.next;
        }

        current = head;
        while (current != null) {
            map.get(current).next = map.get(current.next);
            map.get(current).random = map.get(current.random);
            current = current.next;
        }

        return result;
    }

    private static Node copyRandomListConstantSpace(Node head) {
        Node result = null;
        if (head == null) {
            return head;
        }

        Node current = head;
        while (current != null) {
            Node temp = new Node(current.val);
            Node next = current.next;
            current.next = temp;
            temp.next = next;
            current = current.next.next;
        }

        current = head;
        result = current.next;
        while (current != null) {
            result.next = current.next.next;
            result.random = current.random.next;
            current = current.next.next;
        }

        return result;
    }
}
