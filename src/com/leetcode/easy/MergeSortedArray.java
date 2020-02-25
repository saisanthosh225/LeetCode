package com.leetcode.easy;

public class MergeSortedArray {
	public static void main(String a[]) {
	    int[] nums1 = {1,2,3,0,0,0};
	    int[] nums2 = {2,5,6};
		merge(nums1, 3, nums2, 3);
	}
	
//	 static void merge(int[] nums1, int m, int[] nums2, int n) {
//		 int pos = 0;
//		 for (int i = 0; i < n; i++) {
//			 pos = addItemToNums1(nums1, 0, m + i - 1, nums2[i], 0);
//			 for (int j = m + i - 1; j >= pos; j--) {
//				 nums1[j + 1] = nums1[j];
//			 }
//			 nums1[pos] = nums2[i];
//		 }
//	 }
//
//	 static int addItemToNums1(int[] nums1, int beginIndex, int endIndex, int number, int pos) {
//		 if (beginIndex > endIndex) {
//			 return pos;
//		 }
//
//        int midIndex = (beginIndex + endIndex)/2;
//        int midElement = nums1[midIndex];
//        if (number < midElement) {
//            pos = addItemToNums1(nums1, beginIndex, midIndex - 1, number, midIndex);
//        } else {
//        	pos = addItemToNums1(nums1, midIndex + 1, endIndex, number, midIndex + 1);
//        }
//
//        return pos;
//	 }

	private static void merge(int[] nums1, int m, int[] nums2, int n) {
		int i = m - 1;
		int j = n - 1;
		int k = m + n - 1;
		while (i >= 0 && j >= 0) {
			if (nums1[i] > nums2[j]) {
				nums1[k] = nums1[i];
				i--;
			} else{
				nums1[k] = nums2[j];
				j--;
			}
			k--;
		}

		while (j >= 0) {
			nums1[k] = nums2[j];
			j--;
			k--;
		}
	}
}
