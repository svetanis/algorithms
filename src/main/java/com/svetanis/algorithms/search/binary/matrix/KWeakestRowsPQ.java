package com.svetanis.algorithms.search.binary.matrix;

import static java.util.Comparator.comparingInt;

import java.util.Arrays;
import java.util.PriorityQueue;

// 1337. The K Weakest Rows in a Matrix

// Given an m x n grid of soldiers (1s) and civilians (0s), each row all
// 1s and then all 0s, return the indices of the k weakest rows, weakest
// first. A row is weaker when it has fewer soldiers, or the same number
// and a smaller index.

// Count each row's soldiers with a binary search for its first 0, as in
// KWeakestRows. Then keep only the k weakest rows seen so far in a
// max-heap: its top is the strongest of them -- most soldiers, and on a
// tie the larger index -- so when the heap grows past k, the top is the
// one to throw out. At the end the heap pops strongest first, so the
// answer is filled from the back.

// Time: O(m log n + m log k) -- a search per row, a heap of at most k + 1
// Space: O(k)

// Siblings:
//   KWeakestRows (1337) -- the same count per row, then a stable sort of
//     all m row indices: O(m log n + m log m).

public final class KWeakestRowsPQ {

	public static int[] kWeakestRows(int[][] grid, int k) {
		int m = grid.length;
		// MAX-HEAP: the strongest kept row on top -- more soldiers, then the larger index
		PriorityQueue<int[]> pq = new PriorityQueue<>(comparingInt((int[] a) -> a[1])
				.thenComparingInt(a -> a[0]).reversed());
		for (int i = 0; i < m; i++) {
			int ones = binary(grid[i]); // COUNT row i's soldiers
			pq.offer(new int[] { i, ones }); // ADD { row, soldiers }
			if (pq.size() > k) {
				pq.poll(); // DROP the strongest: it is not among the k weakest
			}
		}
		int[] result = new int[k];
		while (!pq.isEmpty()) {
			result[--k] = pq.poll()[0]; // FILL from the back: the heap gives the strongest first
		}
		return result; // REPORT
	}

	private static int binary(int[] a) {
		int left = 0;
		int right = a.length; // n, not n - 1: an all-soldier row's first 0 is past the end
		while (left < right) { // SEARCH: the first 0
			int mid = left + (right - left) / 2;
			if (a[mid] == 0) { // TEST: a civilian?
				right = mid; // T: keep mid
			} else {
				left = mid + 1; // F: drop mid
			}
		}
		return left; // REPORT: the first 0's index, which is the soldier count
	}

	public static void main(String[] args) {
		int[][] m1 = { { 1, 1, 0, 0, 0 }, { 1, 1, 1, 1, 0 }, //
				{ 1, 0, 0, 0, 0 }, { 1, 1, 0, 0, 0 }, { 1, 1, 1, 1, 1 } };
		System.out.println(Arrays.toString(kWeakestRows(m1, 3))); // [2, 0, 3]

		int[][] m2 = { { 1, 0, 0, 0 }, { 1, 1, 1, 1 }, { 1, 0, 0, 0 }, //
				{ 1, 0, 0, 0 }, };
		System.out.println(Arrays.toString(kWeakestRows(m2, 2))); // [0, 2]
	}
}