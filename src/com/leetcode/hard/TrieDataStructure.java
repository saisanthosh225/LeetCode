package com.leetcode.hard;

import java.util.HashMap;
import java.util.Map;

class Trie {
    class TrieNode {
        Map<Character, TrieNode> children;
        boolean isEndOfWord;

        TrieNode() {
            children = new HashMap<>();
            isEndOfWord = false;
        }
    }

    final TrieNode root;

    Trie() {
        root = new TrieNode();
    }

    void insert(String word) {
        TrieNode current = root;
        int length = word.length();
        for (int i = 0; i < length; i++) {
            TrieNode node = current.children.get(word.charAt(i));
            if (node == null) {
                node = new TrieNode();
                current.children.put(word.charAt(i), node);
            }
            current = node;
        }
        current.isEndOfWord = true;
    }

    boolean search(String word) {
        TrieNode current = root;
        for (int i = 0; i < word.length(); i++) {
            TrieNode node = current.children.get(word.charAt(i));
            if (node == null) {
                return false;
            }

            current = node;
        }

        return current.isEndOfWord;
    }

    void deleteWord(String word) {
        delete(root, word, 0);
    }

    boolean delete(TrieNode current, String word, int index) {
        if (word.length() == index) {
            if (!current.isEndOfWord) {
                return false;
            }
            current.isEndOfWord = false;
            return current.children.size() == 0;
        }

        Character ch = word.charAt(index);
        TrieNode node = current.children.get(ch);
        if (node == null) {
            return false;
        }

        boolean deleteNode = delete(node, word, index + 1);
        if (deleteNode) {
            current.children.remove(ch);
            return current.children.size() == 0;
        }
        return false;
    }
}

public class TrieDataStructure {
    public static void main(String a[]) {
         String[] keys = {"a", "answer", "any", "answer", "any", "by", "bye", "their"};
         Trie trie = new Trie();
         for (String key: keys) {
             trie.insert(key);
         }
         System.out.println(trie.search("answer"));
         trie.deleteWord("any");
         System.out.println(trie.search("any"));
    }
}
