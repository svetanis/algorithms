package com.svetanis.algorithms.sorting.mergesort;

import java.util.Arrays;

// 977. Squares of a Sorted Array
//
// Input: an array sorted in non-decreasing order, negatives allowed.
// Return: nothing; the array is overwritten with the squares of its numbers, sorted in
// non-decreasing order.
//
// The one idea: the squares form two sorted runs that meet at the pivot, the index of
// the first non-negative number. Left of the pivot the squares shrink as the index
// rises; from the pivot on they grow. So read the left run backwards from pivot - 1 and
// the right run forwards from pivot -- both outward, smallest square first -- and merge
// them as in merge sort: WRITE the smaller square into the next slot. The output fills
// from the front, smallest first.
// With no non-negative number at all, the pivot is n and the whole array is the left
// run; the merge then just drains it backwards.
//
// Sibling: twopointers.SquaringSortedArray -- converges INWARD from both ends instead,
//   writing the larger square first, so its output fills from the back.
//
// Time: O(n) -- a linear scan for the pivot, then every number is merged once.
// Space: O(n) -- the squares are merged into a new array, then copied back.

public final class SortSquares {

	public static void sort(int[] a) {
		int pivot = pivot(a);
		int[] temp = merge(a, pivot);
		for (int i = 0; i < a.length; i++) {
			a[i] = temp[i];                 // COPY BACK: sort overwrites its input
		}
	}

	private static int[] merge(int[] a, int pivot) {
		int n = a.length;
		int i = pivot - 1;                  // START: the left run, read backwards
		int j = pivot;                      // START: the right run, read forwards
		int k = 0;                          // START: the front of the output

		int[] temp = new int[n];
		while (i >= 0 && j < n) {           // STOP: one run is used up
			int sqr1 = a[i] * a[i];         // COMPARE
			int sqr2 = a[j] * a[j];
			if (sqr1 < sqr2) {
				temp[k] = sqr1;             // WRITE the smaller square
				i--;                        // MOVE the left run outward
			} else {
				temp[k] = sqr2;             // WRITE the smaller square
				j++;                        // MOVE the right run outward
			}
			k++;                            // NEXT SLOT
		}

		while (i >= 0) {
			temp[k++] = a[i] * a[i];        // DRAIN what is left of the left run
			i--;
		}

		while (j < n) {
			temp[k++] = a[j] * a[j];        // DRAIN what is left of the right run
			j++;
		}
		return temp;
	}

	private static int pivot(int[] a) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] >= 0) {
				return i;                   // FOUND the first non-negative number
			}
		}
		return a.length;                    // NONE: every number is negative
	}

	public static void main(String[] args) {
		int[] a1 = { -6, -3, -1, 2, 4, 5 };
		sort(a1);
		System.out.println(Arrays.toString(a1)); // [1, 4, 9, 16, 25, 36]

		int[] a2 = { -5, -4, -2, 0, 1 };
		sort(a2);
		System.out.println(Arrays.toString(a2)); // [0, 1, 4, 16, 25]

		int[] a3 = { -4, -1, 0, 3, 10 };
		sort(a3);
		System.out.println(Arrays.toString(a3)); // [0, 1, 9, 16, 100]

		int[] a4 = { -3, -2, -1 };               // every number negative
		sort(a4);
		System.out.println(Arrays.toString(a4)); // [1, 4, 9]
	}
}
