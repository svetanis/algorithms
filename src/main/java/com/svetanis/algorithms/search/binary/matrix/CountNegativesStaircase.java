package com.svetanis.algorithms.search.binary.matrix;

// 1351. Count Negative Numbers in a Sorted Matrix

// Given an n x m grid (n rows, m columns) whose rows and columns are each
// sorted, return how many of its cells are negative.
//   countDescending -- rows and columns non-increasing: LeetCode's 1351.
//   countAccending  -- rows and columns non-decreasing: the mirror image.

// No binary search: a walk from a corner where the two directions
// disagree. In a descending grid stand at the bottom-left. A negative
// cell means the rest of its row, to the right, is negative too: count
// them all and step up. A cell that is not negative means everything
// above it in its column is not negative either: step right. Each step
// retires a whole row or a whole column, so the walk ends within n + m
// steps. The ascending grid is the same walk from the top-right, where a
// negative cell carries everything to its left.

// Time: O(n + m) -- each step drops one row or one column
// Space: O(1)

// Siblings:
//   CountNegativesBinary (1351) -- a binary search in each row for where
//     the negatives start, O(n log m).
//   KSmallestInMSortedMatrixBinary (378) -- the same bottom-left walk on
//     an ascending grid, counting the cells <= a value instead of < 0.

public final class CountNegativesStaircase {

	public static int countDescending(int[][] matrix) {
		int n = matrix.length;
		int m = matrix[0].length;
		int count = 0;
		int row = n - 1; // START bottom-left
		int col = 0;
		while (valid(row, col, n, m)) {
			if (matrix[row][col] < 0) { // TEST: negative?
				count += m - col; // COUNT: this cell and the rest of its row to the right
				row--; // UP: this row is done
			} else {
				col++; // RIGHT: this cell and the whole column above it are not negative
			}
		}
		return count; // REPORT
	}

	public static int countAccending(int[][] matrix) {
		int n = matrix.length;
		int m = matrix[0].length;
		int count = 0;
		int row = 0; // START top-right
		int col = m - 1;
		while (valid(row, col, n, m)) {
			if (matrix[row][col] < 0) { // TEST: negative?
				count += col + 1; // COUNT: this cell and everything to its left in the row
				row++; // DOWN: this row is done
			} else {
				col--; // LEFT: this cell and the whole column below it are not negative
			}
		}
		return count; // REPORT
	}

	private static boolean valid(int row, int col, int n, int m) {
		return row >= 0 && row < n && col >= 0 && col < m; // INSIDE the grid?
	}

	public static void main(String[] args) {
		int[][] m1 = { { -3, -2, -1, 1 }, { -2, 2, 3, 4 }, { 4, 5, 7, 8 } };
		System.out.println(countAccending(m1)); // 4

		// rows not sorted (-10 before -25): outside the method's promise
		int[][] m2 = { { -10, -25, 30, 40 }, { -15, -29, 35, 45 }, { -27, 20, 37, 48 }, { -32, 33, 39, 50 }, };
		System.out.println(countAccending(m2)); // 6

		int[][] m3 = { { 5, 4, 2, 1 }, { 3, 2, 1, -1 }, { 2, -1, -2, -3 }, { 1, -2, -3, -5 }, };
		System.out.println(countDescending(m3)); // 7

		int[][] m4 = { { 4, 3, 2, -1 }, { 3, 2, 1, -1 }, { 1, 1, -1, -2 }, { -1, -1, -2, -3 } };
		System.out.println(countDescending(m4)); // 8

		int[][] m5 = { { 3, 2 }, { 1, 0 } };
		System.out.println(countDescending(m5)); // 0
	}
}