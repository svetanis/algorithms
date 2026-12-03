package com.svetanis.algorithms.sorting.mergesort;

import java.util.Arrays;

// 88. Merge Sorted Array
//
// Input: larger (LeetCode's nums1) of length m + n, whose first m slots hold sorted numbers and
// whose last n slots are spare; smaller (nums2) holding n sorted numbers. On LeetCode:
// 0 <= m, n <= 200, 1 <= m + n <= 200, values between -10^9 and 10^9. Returns nothing: larger is
// overwritten with all m + n numbers in non-decreasing order.
//
// The one idea: fill larger from its far end, largest first. i points at the largest of the m
// real numbers of larger not yet moved, j at the largest number of smaller not yet placed, and k
// at the next slot to fill, counting down from m + n - 1. The larger of the two fronts goes into
// slot k. Writing from the back never overwrites a number still to be read: while smaller has a
// number left, k = i + j + 1, which is past i. When smaller is used up the rest of larger is
// already where it belongs, so the loop stops there.
//
// Time: O(m + n) -- every slot is written once.
// Space: O(1) -- three indices; the merge happens inside larger.
//
// Siblings: MergeFirstSortedArrayIntoSecondSortedArray -- the same merge, finding the count of
// real numbers from the two lengths instead of being told m.

public final class MergeFirstSortedArrayIntoSecondSortedArray88 {

	public static void merge(int[] larger, int m, int[] smaller, int n) {

		int i = m - 1; // largest real number of larger, not yet moved
		int j = n - 1; // largest number of smaller, not yet placed
		int k = m + n - 1; // next slot to fill, from the back

		while (j >= 0) { // STOP: smaller is used up, the rest of larger is in place
			if (i >= 0 && larger[i] > smaller[j]) { // TAKE the larger front
				larger[k] = larger[i];
				i--;
			} else {
				larger[k] = smaller[j];
				j--;
			}
			k--;
		}
	}

	public static void main(String[] args) {
		int[] smaller = { 2, 5, 6 };
		int[] larger = { 1, 2, 3, 0, 0, 0 };
		merge(larger, 3, smaller, 3);
		System.out.println(Arrays.toString(larger)); // [1, 2, 2, 3, 5, 6]

		int[] one = { 1 };
		merge(one, 1, new int[0], 0);
		System.out.println(Arrays.toString(one)); // [1]

		int[] zero = { 0 };
		merge(zero, 0, new int[] { 1 }, 1);
		System.out.println(Arrays.toString(zero)); // [1]
	}
}
