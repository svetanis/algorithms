package com.svetanis.algorithms.search.binary.matrix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// 1337. The K Weakest Rows in a Matrix

// Given an m x n grid of soldiers (1s) and civilians (0s), each row all
// 1s and then all 0s, return the indices of the k weakest rows, weakest
// first. A row is weaker when it has fewer soldiers, or the same number
// and a smaller index.

// Each row reads 1 1 1 0 0, so its soldier count is the index of its
// first 0 -- one binary search per row, where "is this cell 0?" reads
// F F F T T, and the answer can be n itself when the row is all
// soldiers. Then sort the row indices by count. The tie rule comes free:
// List.sort is stable, so rows with equal counts keep their index order.

// Time: O(m log n + m log m) -- a search per row, then a sort of m indices
// Space: O(m)

// Siblings:
//   KWeakestRowsPQ (1337) -- the same count per row, then a max-heap that
//     keeps only the k weakest instead of a full sort: O(m log n + m log k).

public final class KWeakestRows {

	public static int[] kWeakestRows(int[][] grid, int k) {
		int m = grid.length;
		int[] soldiers = new int[m];
		List<Integer> indexes = new ArrayList<>();
		for (int i = 0; i < m; i++) {
			indexes.add(i);
			int ones = binary(grid[i]); // COUNT row i's soldiers: the index of its first 0
			soldiers[i] = ones;
		}
		indexes.sort(Comparator.comparingInt(index -> soldiers[index])); // SORT by soldiers; stable, so ties stay in index order
		int[] result = new int[k];
		for (int i = 0; i < k; i++) {
			result[i] = indexes.get(i); // TAKE the k weakest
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