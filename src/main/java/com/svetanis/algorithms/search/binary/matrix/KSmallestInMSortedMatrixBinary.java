package com.svetanis.algorithms.search.binary.matrix;

import static java.lang.Math.max;
import static java.lang.Math.min;

// 378. Kth Smallest Element in a Sorted Matrix

// Given an n x n matrix whose rows and columns are each sorted ascending,
// return the kth smallest element (duplicates count separately).

// Search the VALUES, not the cells: the answer lies between the top-left
// and the bottom-right. For a candidate value v, count the cells <= v
// with a staircase walk from the bottom-left: a cell > v means everything
// to its right in that row is too, so go up; otherwise the whole column
// above it is <= v, so count it and go right. "count(v) >= k" reads
// F F F T T T over the values, and the first T is the answer -- always a
// value in the matrix, because the count only changes at matrix values.

// Two methods, the same staircase count:
//   kSmallest  -- the first-T loop: T keeps mid, F drops it.
//   kSmallest2 -- the walk also reports the largest cell <= mid and the
//                 smallest cell > mid; count == k returns the first at
//                 once, otherwise the search jumps to the second or the
//                 first instead of to mid.

// Time: O(n log(max - min)) -- each count is one staircase walk, O(n)
// Space: O(1)

// Siblings:
//   sorting/kwaymerge/KSmallestInMSortedMatrixPQ -- a heap merging the
//     rows, O(k log n).
//   binary/invariant/KthSmallestInMultiplicationMatrix (668) -- the same
//     count-the-values search on a table that is never built.

public final class KSmallestInMSortedMatrixBinary {

	public static int kSmallest(int[][] matrix, int k) {
		int n = matrix.length;
		int low = matrix[0][0]; // the boxes: every value from the smallest...
		int high = matrix[n - 1][n - 1]; // ...to the largest
		while (low < high) { // SEARCH: the first value v with count(v) >= k
			int mid = low + (high - low) / 2;
			if (countLessOrEqual(matrix, mid, k)) { // TEST: at least k cells <= mid?
				high = mid; // T: keep mid
			} else {
				low = mid + 1; // F: drop mid
			}
		}
		return low; // REPORT: a T always exists -- the largest value counts all n * n
	}

	private static boolean countLessOrEqual(int[][] matrix, int mid, int k) {
		int n = matrix.length;
		int count = 0;
		int row = n - 1; // START bottom-left
		int col = 0;
		while (row >= 0 && col < n) {
			if (matrix[row][col] > mid) { // TEST: above mid?
				row--; // UP: this cell and the rest of its row are > mid
			} else {
				col++; // RIGHT: this cell and the whole column above it are <= mid
				count += row + 1; // COUNT the column's cells, rows 0..row
			}
		}
		return count >= k; // REPORT: at least k cells <= mid?
	}

	public static int kSmallest2(int[][] matrix, int k) {
		int n = matrix.length;
		int low = matrix[0][0]; // the boxes: every value from the smallest...
		int high = matrix[n - 1][n - 1]; // ...to the largest
		while (low < high) { // SEARCH: the same first value v with count(v) >= k
			int mid = low + (high - low) / 2;
			Result result = count(matrix, mid); // COUNT the cells <= mid, and the nearest cells on each side
			if (result.count() == k) { // TEST: exactly k?
				return result.below(); // FOUND: exactly k cells <= mid, the largest of them is the kth
			}
			if (result.count() < k) { // TEST: too few?
				low = result.above(); // F: too few; the next value worth trying is the smallest cell > mid
			} else {
				high = result.below(); // T: too many; the largest cell <= mid is still a candidate
			}
		}
		return low; // REPORT
	}

	// the same staircase walk, also tracking the cells nearest mid on each side
	private static Result count(int[][] matrix, int mid) {
		int n = matrix.length;
		int count = 0;
		int row = n - 1; // START bottom-left
		int col = 0;
		int below = matrix[0][0]; // the largest cell <= mid
		int above = matrix[n - 1][n - 1]; // the smallest cell > mid
		while (row >= 0 && col < n) {
			if (matrix[row][col] > mid) { // TEST: above mid?
				above = min(above, matrix[row][col]); // NEAREST above mid so far
				row--; // UP
			} else {
				below = max(below, matrix[row][col]); // NEAREST at or below mid so far
				col++; // RIGHT
				count += row + 1; // COUNT
			}
		}
		return new Result(below, above, count); // REPORT
	}

	// what one staircase walk reports about mid
	private record Result(int below, int above, int count) {
	}

	public static void main(String[] args) {
		int[][] m1 = { { 1, 4 }, { 2, 5 } };
		System.out.println(kSmallest(m1, 2) + " " + kSmallest2(m1, 2)); // 2 2

		int[][] m2 = { { -5 } };
		System.out.println(kSmallest(m2, 1) + " " + kSmallest2(m2, 1)); // -5 -5

		int[][] m3 = { { 2, 6, 8 }, { 3, 7, 10 }, { 5, 8, 11 } };
		System.out.println(kSmallest(m3, 5) + " " + kSmallest2(m3, 5)); // 7 7

		int[][] m4 = { { 1, 5, 9 }, { 10, 11, 13 }, { 12, 13, 15 } };
		System.out.println(kSmallest(m4, 8) + " " + kSmallest2(m4, 8)); // 13 13
	}
}
