package com.svetanis.algorithms.search.binary.matrix;

// 240. Search a 2D Matrix II

// Given an n x m grid whose rows and columns are each sorted ascending,
// return whether target is in it. Nothing links one row's end to the
// next row's start, so the grid cannot be read as one sorted array.

// Stand at the top-right corner. Everything to its left in the row is
// smaller, everything below it in the column is bigger -- the two
// directions disagree, so one comparison always retires something. A
// cell bigger than target rules out its whole column, since everything
// below is bigger still: step left. A cell smaller than target rules out
// its whole row, since everything to its left is smaller still: step
// down. The walk falls off the grid within n + m steps. The first test
// turns away a target outside [top-left, bottom-right] without walking.

// Time: O(n + m) -- each step retires a row or a column
// Space: O(1)

// Siblings -- one walk, five return types:
//   SortedMatrixSaddlebackSearchSubmit (240) -- true or false. (this file)
//   SortedMatrixSaddlebackSearch -- one matching cell, or {-1, -1}.
//   SortedMatrixSaddlebackSearchFirst -- the match with the smallest row,
//     then the smallest column.
//   SortedMatrixSaddlebackSearchAll -- every matching cell.
//   SortedMatrixSaddlebackSearchCount -- how many cells match.
//   SortedMatrixSearch -- no walk: a scan of every cell, in any order.
//   Search2DMatrix74 (74) -- a grid that IS one sorted array: one binary
//     search over n * m boxes.

public final class SortedMatrixSaddlebackSearchSubmit {

	public static boolean search(int[][] matrix, int target) {
		int n = matrix.length;
		int m = matrix[0].length;
		int row = 0; // START top-right
		int col = m - 1;
		if (target < matrix[0][0] || target > matrix[n - 1][m - 1]) {
			return false; // OUTSIDE: below the smallest or above the largest
		}
		while (row < n && col >= 0) {
			if (matrix[row][col] == target) {
				return true; // FOUND
			}
			if (matrix[row][col] > target) {
				--col; // LEFT: this column, from here down, is bigger than target
			} else {
				++row; // DOWN: this row, from here left, is smaller than target
			}
		}
		return false; // ABSENT: walked off the grid
	}

	public static void main(String[] args) {
		int[][] matrix1 = { { 10, 20, 30, 40 }, { 15, 25, 35, 45 }, { 27, 29, 37, 48 }, { 32, 33, 39, 50 } };
		System.out.println(search(matrix1, 29)); // true

		int[][] matrix2 = { { 2, 2, 3, 5 }, { 3, 4, 5, 6 }, { 3, 5, 6, 8 }, { 3, 6, 7, 9 } };
		System.out.println(search(matrix2, 6)); // true

		int[][] matrix3 = { { 2, 2, 3, 5 }, { 3, 4, 6, 6 }, { 3, 5, 6, 6 }, { 3, 6, 6, 9 } };
		System.out.println(search(matrix3, 7)); // false

		int[][] matrix4 = { { 6, 6, 6, 6 }, { 6, 6, 6, 6 }, { 6, 6, 6, 6 }, { 6, 6, 6, 6 } };
		System.out.println(search(matrix4, 6)); // true
	}
}
