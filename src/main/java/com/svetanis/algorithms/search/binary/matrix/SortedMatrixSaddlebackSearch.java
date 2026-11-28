package com.svetanis.algorithms.search.binary.matrix;

import java.util.Arrays;

// Search a 2D Matrix II, returning the cell (no LeetCode number; 240 asks
// only for true or false)

// Given an n x m grid whose rows and columns are each sorted ascending,
// return { row, col } of a cell holding x -- with duplicates, the first
// one the walk reaches -- or { -1, -1 } when x is absent.

// Stand at the top-right corner. Everything to its left in the row is
// smaller, everything below it in the column is bigger -- the two
// directions disagree, so one comparison always retires something. A
// cell bigger than x rules out its whole column: step left. A cell
// smaller than x rules out its whole row: step down. The walk falls off
// the grid within n + m steps. The first test turns away an x outside
// [top-left, bottom-right] without walking.

// Time: O(n + m) -- each step retires a row or a column
// Space: O(1)

// Siblings -- one walk, five return types:
//   SortedMatrixSaddlebackSearchSubmit (240) -- true or false.
//   SortedMatrixSaddlebackSearch -- one matching cell, or {-1, -1}. (this file)
//   SortedMatrixSaddlebackSearchFirst -- the match with the smallest row,
//     then the smallest column.
//   SortedMatrixSaddlebackSearchAll -- every matching cell.
//   SortedMatrixSaddlebackSearchCount -- how many cells match.
//   SortedMatrixSearch -- no walk: a scan of every cell, in any order.

public final class SortedMatrixSaddlebackSearch {

  public static int[] search(int[][] matrix, int x) {
    int n = matrix.length;
    int m = matrix[0].length;
    int row = 0; // START top-right
    int col = m - 1;

    if (x < matrix[0][0] || x > matrix[n - 1][m - 1]) {
      return new int[] { -1, -1 }; // OUTSIDE: below the smallest or above the largest
    }

    while (row < n && col >= 0) {
      if (matrix[row][col] == x) {
        return new int[] { row, col }; // FOUND
      }
      if (matrix[row][col] > x) {
        --col; // LEFT: this column, from here down, is bigger than x
      } else {
        ++row; // DOWN: this row, from here left, is smaller than x
      }
    }
    return new int[] { -1, -1 }; // ABSENT: walked off the grid
  }

  public static void main(String[] args) {
    int[][] matrix1 = { { 10, 20, 30, 40 },
                        { 15, 25, 35, 45 },
                        { 27, 29, 37, 48 },
                        { 32, 33, 39, 50 } };
    System.out.println(Arrays.toString(search(matrix1, 29))); // [2, 1]

    int[][] matrix2 = { { 2, 2, 3, 5 },
                        { 3, 4, 5, 6 },
                        { 3, 5, 6, 8 },
                        { 3, 6, 7, 9 } };
    System.out.println(Arrays.toString(search(matrix2, 6))); // [1, 3]

    int[][] matrix3 = { { 2, 2, 3, 5 },
                        { 3, 4, 6, 6 },
                        { 3, 5, 6, 6 },
                        { 3, 6, 6, 9 } };
    System.out.println(Arrays.toString(search(matrix3, 7))); // [-1, -1]

    int[][] matrix4 = { { 6, 6, 6, 6 },
                        { 6, 6, 6, 6 },
                        { 6, 6, 6, 6 },
                        { 6, 6, 6, 6 } };
    System.out.println(Arrays.toString(search(matrix4, 6))); // [0, 3]
  }
}
