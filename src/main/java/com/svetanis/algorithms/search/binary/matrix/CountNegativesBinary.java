package com.svetanis.algorithms.search.binary.matrix;

// 1351. Count Negative Numbers in a Sorted Matrix

// Given an n x m grid (n rows, m columns) whose rows and columns are
// each sorted non-increasing, return how many of its cells are negative.

// In each row the negatives sit together at the right end, so one binary
// search per row finds where they start: the boxes are the row's columns,
// and "is this cell negative?" reads F F F T T T. The columns being sorted
// too gives two shortcuts before the search. A row whose last cell is
// above zero has no negatives. A row whose first cell is negative is
// negative all the way across -- and so is every row below it, because
// each column only goes down.

// Time: O(n log m) -- one binary search over m columns in each of n rows
// Space: O(1)

// Siblings:
//   CountNegativesStaircase (1351) -- the same count with no binary search:
//     a walk from the bottom-left corner, O(n + m).

public final class CountNegativesBinary {

	public static int countDescending(int[][] matrix) {
		int n = matrix.length;
		int m = matrix[0].length;
		int count = 0;
		for (int i = 0; i < n; i++) {
			// no negative numbers in the row
			if (matrix[i][m - 1] > 0) {
				continue; // SKIP: the row's smallest cell is above zero
			}
			// all numbers in the row are negative
			if (matrix[i][0] < 0) {
				count += (n - i) * m; // COUNT this row and every row below it: the columns only go down
				break; // STOP: nothing is left to count
			}

			int left = 0;
			int right = m - 1;
			while (left <= right) { // SEARCH: the first negative column in row i
				int mid = left + (right - left) / 2;
				if (matrix[i][mid] < 0) { // TEST: negative?
					right = mid - 1; // T: the first negative is mid or to its left
				} else {
					left = mid + 1; // F: drop mid
				}
			}
			count += m - left; // COUNT: left is the first negative column, or m when there is none
		}
		return count; // REPORT
	}

	public static void main(String[] args) {
		int[][] m1 = { { 4, 3, 2, -1 }, { 3, 2, 1, -1 }, { 1, 1, -1, -2 }, { -1, -1, -2, -3 } };
		System.out.println(countDescending(m1)); // 8

		int[][] m2 = { { 3, 2 }, { 1, 0 } };
		System.out.println(countDescending(m2)); // 0

		int[][] m3 = { { 5, 4, 2, 1 }, { 3, 2, 1, -1 }, { 2, -1, -2, -3 }, { 1, -2, -3, -5 }, };
		System.out.println(countDescending(m3)); // 7
	}
}