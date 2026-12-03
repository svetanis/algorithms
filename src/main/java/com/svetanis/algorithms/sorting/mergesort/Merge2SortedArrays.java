package com.svetanis.algorithms.sorting.mergesort;

import java.util.Arrays;

// Merge two sorted arrays into a new one (GeeksforGeeks; no LeetCode number)
//
// Input: two arrays a and b, each sorted in non-decreasing order; either may be empty. Returns a
// new sorted array holding every number of both.
//
// The one idea: i points at the smallest number of a not yet written and j at the smallest number
// of b not yet written. The next number of the result is the smaller of those two fronts, because
// every other number of a is at least a[i] and every other number of b is at least b[j]. Write it
// and move that index on. When one array is used up, the rest of the other is already in order and
// is copied across.
// A shortcut comes first: if the last number of one array is below the first number of the other,
// the answer is the two arrays one after the other, with no comparing.
//
// Time: O(n + m) -- every number is written once.
// Space: O(n + m) -- the returned array.
//
// Siblings: Merge2SortedArraysInPlace -- the same merge with no new array, the result split
// across the two inputs; MergeFirstSortedArrayIntoSecondSortedArray88 (88) -- B merged into A's
// spare room.

public final class Merge2SortedArrays {

	public static int[] mergeSorted(int[] a, int[] b) {
		int n = a.length;
		int m = b.length;

		if (n == 0 || m == 0) { // EMPTY: a[n - 1] and b[m - 1] below would not exist
			return merge(a, b);
		}

		if (a[n - 1] < b[0]) { // SHORTCUT: all of a comes before all of b
			return mergeInOrder(a, b);
		}

		if (b[m - 1] < a[0]) { // SHORTCUT: all of b comes before all of a
			return mergeInOrder(b, a);
		}
		return merge(a, b);
	}

	private static int[] merge(int[] a, int[] b) {
		int n = a.length;
		int m = b.length;
		int i = 0, j = 0, k = 0;
		int[] c = new int[n + m];
		while (i < n && j < m) {
			if (a[i] <= b[j]) { // TAKE the smaller front; <= keeps a's number first on a tie
				c[k] = a[i++];
			} else {
				c[k] = b[j++];
			}
			k++;
		}
		if (i < n) { // DRAIN: b is used up
			for (int p = i; p < n; ++p) {
				c[k++] = a[p];
			}
		}
		if (j < m) { // DRAIN: a is used up
			for (int p = j; p < m; ++p) {
				c[k++] = b[p];
			}
		}
		return c;
	}

	// first, then second: no comparing
	private static int[] mergeInOrder(int[] first, int[] second) {
		int n = first.length;
		int m = second.length;
		int[] c = new int[n + m];

		int k = 0;
		for (int i = 0; i < n; ++i) { // COPY first
			c[k++] = first[i];
		}
		for (int i = 0; i < m; ++i) { // COPY second
			c[k++] = second[i];
		}
		return c;
	}

	public static void main(String[] args) {
		int[] a = { 2, 8, 13, 15, 20 };
		int[] b = { 5, 7, 9, 25 };
		System.out.println(Arrays.toString(mergeSorted(a, b))); // [2, 5, 7, 8, 9, 13, 15, 20, 25]

		int[] c = { 1, 2 };
		int[] d = { 3, 4, 5 };
		System.out.println(Arrays.toString(mergeSorted(c, d))); // [1, 2, 3, 4, 5]

		int[] e = {};
		int[] f = { 3, 4 };
		System.out.println(Arrays.toString(mergeSorted(e, f))); // [3, 4]
	}
}
