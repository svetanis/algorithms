package com.svetanis.algorithms.sorting.mergesort;

import java.util.Arrays;

// Merge the two sorted halves of an array (GeeksforGeeks; no LeetCode number)
//
// Input: an array that is two sorted runs one after the other, so it goes down at most once --
// at one place a number is larger than the number after it. The runs need not be the same length.
// Sorts the array in place into non-decreasing order.
//
// The one idea: the single place where a number is larger than its right neighbour is the cut;
// the second run starts just after it. Merging the two runs is then the ordinary merge step of
// merge sort: i walks the first run, j the second, and the smaller front is written next into a
// temporary array. If the array never goes down it is already sorted and nothing is done. The
// merged result is copied back over the input.
//
// Time: O(n) -- one scan for the cut, one merge, one copy.
// Space: O(n) -- the temporary array.
//
// Siblings: impl.MergeSort -- the same merge step, applied to halves it has just sorted itself.

public final class MergeTwoHalves {

	public static void sort(int[] a) {
		int n = a.length;
		int index = pivot(a);
		if (index == 0) { // NEVER GOES DOWN: already sorted
			return;
		}

		int[] temp = merge(a, index);

		for (int i = 0; i < n; i++) { // COPY BACK: sort overwrites its input
			a[i] = temp[i];
		}
	}

	private static int[] merge(int[] a, int pivot) {
		int n = a.length;
		int i = 0, k = 0, j = pivot; // the first run is 0..pivot - 1, the second pivot..n - 1
		int[] temp = new int[n];
		while (i < pivot && j < n) {
			if (a[i] < a[j]) { // TAKE the smaller front
				temp[k] = a[i++];
			} else {
				temp[k] = a[j++];
			}
			k++;
		}

		while (i < pivot) { // DRAIN what is left of the first run
			temp[k++] = a[i++];
		}

		while (j < n) { // DRAIN what is left of the second run
			temp[k++] = a[j++];
		}
		return temp;
	}

	// the index where the second run starts, or 0 when the array never goes down
	private static int pivot(int[] a) {
		int n = a.length;
		int index = 0;
		for (int i = 0; i < n - 1; i++) {
			if (a[i] > a[i + 1]) { // FOUND the cut
				index = i + 1;
				break;
			}
		}
		return index;
	}

	public static void main(String[] args) {
		int[] a1 = { 2, 3, 8, -1, 7, 10 };
		int[] a2 = { -4, 6, 9, -1, 3 };
		sort(a1);
		sort(a2);
		System.out.println(Arrays.toString(a1)); // [-1, 2, 3, 7, 8, 10]
		System.out.println(Arrays.toString(a2)); // [-4, -1, 3, 6, 9]

		int[] a3 = { 1, 2, 3 };
		sort(a3);
		System.out.println(Arrays.toString(a3)); // [1, 2, 3]
	}
}
