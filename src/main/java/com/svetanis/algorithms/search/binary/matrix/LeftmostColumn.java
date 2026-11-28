package com.svetanis.algorithms.search.binary.matrix;

import java.util.Arrays;
import java.util.List;

// 1428. Leftmost Column with at Least a One

// Given a grid of 0s and 1s, each row all 0s and then all 1s, readable
// only through BinaryMatrix's get(row, col) and dimensions(), return the
// index of the leftmost column that holds a 1, or -1 when there is none.

// Each row reads 0 0 0 1 1, so "is this cell 1?" reads F F F T T: one
// binary search per row finds that row's first 1, and the answer is the
// smallest of them. The search runs over [0, cols - 1], so an all-zero
// row still ends on a column -- its last one, which holds a 0. The check
// after the loop is what keeps that row out of the minimum.

// Time: O(rows log cols) -- one search per row
// Space: O(1)

// Siblings:
//   RowWithMaxOnesBinary, RowWithMaxOnesStaircase -- the same 0s-then-1s
//     rows, asking which row has the most 1s. That row's first 1 is this
//     problem's answer, so the staircase walk there answers this one too,
//     in O(rows + cols).

public final class LeftmostColumn {

	public int lmc(BinaryMatrix bm) {
		int min = Integer.MAX_VALUE;
		List<Integer> dimensions = bm.dimensions();
		int rows = dimensions.get(0);
		int cols = dimensions.get(1);
		for (int row = 0; row < rows; row++) {
			int left = 0;
			int right = cols - 1;
			while (left < right) { // SEARCH: the first 1 in this row
				int mid = left + (right - left) / 2;
				if (bm.get(row, mid) == 1) { // TEST: a 1?
					right = mid; // T: keep mid
				} else {
					left = mid + 1; // F: drop mid
				}
			}
			if (bm.get(row, left) == 1) { // CHECK: an all-zero row ends on a 0
				min = Math.min(min, left); // KEEP the leftmost so far
			}
		}
		return min == Integer.MAX_VALUE ? -1 : min; // REPORT: -1 when no row has a 1
	}

	public static void main(String[] args) {
		int[][] matrix = { { 0, 0, 0, 1 }, //
				{ 0, 1, 1, 1 }, //
				{ 0, 0, 1, 1 }, //
				{ 0, 0, 0, 0 } };//
		BinaryMatrix bm = new BinaryMatrix(matrix);
		LeftmostColumn lmc = new LeftmostColumn();
		System.out.println(lmc.lmc(bm)); // 1
	}

	// the two calls the problem gives you, as a nested stand-in for the platform's interface
	private static class BinaryMatrix {

		private int[][] matrix;

		public BinaryMatrix(int[][] matrix) {
			this.matrix = matrix;
		}

		public int get(int row, int col) {
			return matrix[row][col]; // READ one cell
		}

		public List<Integer> dimensions() {
			return Arrays.asList(matrix.length, matrix[0].length); // SIZE: { rows, cols }
		}
	}
}
