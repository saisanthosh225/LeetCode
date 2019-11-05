package com.leetcode.easy;

import java.util.HashMap;
import java.util.Map;

class TrieNode {
	Map<Character,TrieNode> map;
	boolean endOfWord;
	
	public TrieNode() {
		this.map = new HashMap<Character, TrieNode>();
		this.endOfWord = false;
	}
}

class Trie {
	private final TrieNode root;
	
	public Trie() {
		this.root = new TrieNode();
	}
	
	void insert(String word) {
		TrieNode current = root;
		for (int i = 0; i < word.length(); i++) {
			TrieNode node = current.map.get(word.charAt(i));
			if (node == null) {
				node = new TrieNode();
				current.map.put(word.charAt(i), node);
			}
			 current = node;
		}
		
		current.endOfWord = true;
	}
	
	boolean search(String word) {
		if (root == null) {
			return false;
		}
		TrieNode temp = root;
		for (int i = 0; i < word.length(); i++) {
			TrieNode current = temp.map.get(word.charAt(i));
			if (current == null ) {
				return false;
			}
			
			temp = current;
		}
		
		return temp.endOfWord;
	}
	
	boolean delete(String word) {
		return deleteRec(root, word, 0);
	}
	
	boolean deleteRec(TrieNode temp, String word, int index) {
		if (index == word.length()) {
			if (!temp.endOfWord) {
				return false;
			}
			
			temp.endOfWord = false;
			return temp.map.size() == 0;
		}
		
		if (temp == null) {
			return false;
		}
		TrieNode node = temp.map.get(word.charAt(index));
		if (node == null) {
			return false;
		}
		
		if (deleteRec(node, word, index + 1)) {
			temp.map.remove(word.charAt(index));
			return temp.map.size() == 0;
		}
		return false;
	}
}


public class TrieDataStructure {
	public static void main(String a[]) {
		Trie trie = new Trie();
		trie.insert("abc");
		trie.insert("abcd");
		trie.insert("lmn");
		
		System.out.println(trie.search("lmn"));
		trie.delete("lmn");
		System.out.println(trie.search("lmn"));
		System.out.println(trie);
	}
}
