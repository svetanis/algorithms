package com.svetanis.algorithms.search.binary.matrix;

// 1198. Find Smallest Common Element in All Rows

// Given an n x m grid whose rows are each sorted strictly increasing, with
// values from 1 to 10^4, return the smallest value present in every row,
// or -1 when there is none.

// No binary search here: counting. A row has no repeats, so a value is in
// every row exactly when its count reaches n. Read the rows top to bottom,
// each left to right. A count can only reach n while the last row is
// being read, and the last row is read smallest first -- so the first
// value to reach n is the smallest common one.

// Time: O(n * m) -- every cell read once
// Space: O(10^4) -- one counter per possible value

// Siblings: none -- the only 1198 file in the repo.

public final class SmallestCommonElement {

	public static int sce(int[][] matrix) {
		int[] counts = new int[10001]; // one counter per value 1..10^4
		for (int[] row : matrix) {
			for (int element : row) {
				counts[element]++; // COUNT: at most once per row, since a row has no repeats
				if (counts[element] == matrix.length) { // TEST: seen in every row?
					return element; // REPORT: the first to get there is the smallest
				}
			}
		}
		return -1; // NONE
	}

	public static void main(String[] args) {
		int[][] m1 = { { 1, 2, 3, 4 }, { 1, 3, 5, 7 }, { 1, 6, 8, 9 } };
		System.out.println(sce(m1)); // 1

		int[][] m2 = { { 1, 2, 3, 4, 5 }, { 2, 4, 5, 8, 10 }, { 3, 5, 7, 9, 11 }, { 1, 3, 5, 7, 9 } };
		System.out.println(sce(m2)); // 5
	}
}