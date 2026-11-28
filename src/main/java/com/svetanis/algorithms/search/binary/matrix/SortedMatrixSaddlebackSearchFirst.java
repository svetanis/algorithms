package com.svetanis.algorithms.search.binary.matrix;

import java.util.Arrays;

// Search a 2D Matrix II, the first occurrence (no LeetCode number)

// Given an n x m grid whose rows and columns are each sorted ascending,
// return { row, col } of the first cell holding x: the smallest row that
// holds x, and in that row the smallest column. { -1, -1 } when x is
// absent.

// The corner walk from the top-right: a cell bigger than x retires its
// column (step left), a cell smaller retires its row (step down). The
// walk steps down out of a row only after proving the row holds no x, so
// the first match it meets is in the smallest row that holds one. In that
// row the copies of x sit together, so step left along them; the last
// copy is the smallest column. A walk that falls off the grid without a
// match means x is absent.

// Time: O(n + m) -- each step retires a row or a column, and the run of
//   copies in one row is at most m long
// Space: O(1)

// Siblings -- one walk, five return types:
//   SortedMatrixSaddlebackSearchSubmit (240) -- true or false.
//   SortedMatrixSaddlebackSearch -- one matching cell, or {-1, -1}.
//   SortedMatrixSaddlebackSearchFirst -- the match with the smallest row,
//     then the smallest column. (this file)
//   SortedMatrixSaddlebackSearchAll -- every matching cell.
//   SortedMatrixSaddlebackSearchCount -- how many cells match.
//   SortedMatrixSearch -- no walk: a scan of every cell, in any order.

public final class SortedMatrixSaddlebackSearchFirst {

	public static int[] search(int[][] matrix, int x) {
		int n = matrix.length;
		int m = matrix[0].length;
		int row = 0; // START top-right
		int col = m - 1; // columns, not rows: the two differ on any non-square matrix

		if (x < matrix[0][0] || x > matrix[n - 1][m - 1]) {
			return new int[] { -1, -1 }; // OUTSIDE: below the smallest or above the largest
		}

		while (row < n && col >= 0 && x != matrix[row][col]) { // WALK to the first row holding x
			if (matrix[row][col] < x) {
				++row; // DOWN: this row, from here left, is smaller than x
			} else {
				--col; // LEFT: this column, from here down, is bigger than x
			}
		}
		if (row == n || col < 0) {
			return new int[] { -1, -1 }; // ABSENT: walked off the grid without a match
		}

		while (row < n && col != -1 && x == matrix[row][col]) {
			--col; // LEFT along the run of x
		}
		++col; // BACK onto the leftmost x
		return new int[] { row, col }; // REPORT
	}

	public static void main(String[] args) {
		int[][] matrix1 = { { 10, 20, 30, 40 }, { 15, 25, 35, 45 }, { 27, 29, 37, 48 }, { 32, 33, 39, 50 } };
		System.out.println(Arrays.toString(search(matrix1, 29))); // [2, 1]

		int[][] matrix2 = { { 2, 2, 3, 5 }, { 3, 4, 5, 6 }, { 3, 5, 6, 8 }, { 3, 6, 7, 9 } };
		System.out.println(Arrays.toString(search(matrix2, 6))); // [1, 3]

		int[][] matrix3 = { { 2, 2, 3, 5 }, { 3, 4, 6, 6 }, { 3, 5, 6, 6 }, { 3, 6, 6, 9 } };
		System.out.println(Arrays.toString(search(matrix3, 6))); // [1, 2]

		int[][] matrix4 = { { 6, 6, 6, 6 }, { 6, 6, 6, 6 }, { 6, 6, 6, 6 }, { 6, 6, 6, 6 } };
		System.out.println(Arrays.toString(search(matrix4, 6))); // [0, 0]
	}
}
