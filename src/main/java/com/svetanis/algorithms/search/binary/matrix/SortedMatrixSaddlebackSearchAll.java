package com.svetanis.algorithms.search.binary.matrix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Search a 2D Matrix II, reporting every match (no LeetCode number)

// Given an n x m grid whose rows and columns are each sorted ascending,
// return every cell { row, col } that holds x -- an empty list when x is
// absent. Within a row the matches come right to left.

// The corner walk from the top-right: a cell bigger than x retires its
// column (step left), a cell smaller retires its row (step down). On a
// match, the copies of x in that row sit together, ending at col -- read
// them leftward until the row stops holding x, then step down. col stays
// where it is: every column to its right was retired by a cell bigger
// than x higher up, so it is bigger than x in the rows below as well.

// Time: O(n + m + k), k the number of matches -- the walk, plus one read
//   per match; O(n * m) when every cell matches
// Space: O(k) for the list

// Siblings -- one walk, five return types:
//   SortedMatrixSaddlebackSearchSubmit (240) -- true or false.
//   SortedMatrixSaddlebackSearch -- one matching cell, or {-1, -1}.
//   SortedMatrixSaddlebackSearchFirst -- the match with the smallest row,
//     then the smallest column.
//   SortedMatrixSaddlebackSearchAll -- every matching cell. (this file)
//   SortedMatrixSaddlebackSearchCount -- how many cells match: this walk
//     with a counter in place of the list.
//   SortedMatrixSearch -- no walk: a scan of every cell, in any order.

public final class SortedMatrixSaddlebackSearchAll {

  public static List<int[]> search(int[][] matrix, int x) {
    int n = matrix.length;
    int m = matrix[0].length;
    int row = 0; // START top-right
    int col = m - 1; // columns, not rows: the two differ on any non-square matrix
    List<int[]> list = new ArrayList<>();

    while (col >= 0 && row < n) {
      if (matrix[row][col] < x) {
        row++; // DOWN: this row, from here left, is smaller than x
      } else if (matrix[row][col] > x) {
        col--; // LEFT: this column, from here down, is bigger than x
      } else { // matrix[row][col] == x
        int c = col;
        while (c >= 0 && matrix[row][c] == x) { // COLLECT the run of x in this row, right to left
          list.add(new int[] { row, c });
          c--;
        }
        row++; // DOWN: this row holds no more x
      }
    }
    return list; // REPORT
  }

  private static void printLines(List<int[]> cells) {
    for (int[] cell : cells) {
      System.out.println(Arrays.toString(cell)); // PRINT one { row, col }
    }
    System.out.println();
  }

  public static void main(String[] args) {
    int[][] matrix1 = { { 10, 20, 30, 40 },
                        { 15, 25, 35, 45 },
                        { 27, 29, 37, 48 },
                        { 32, 33, 39, 50 } };
    printLines(search(matrix1, 29));

    int[][] matrix2 = { { 2, 2, 3, 5 },
                        { 3, 4, 5, 6 },
                        { 3, 5, 6, 8 },
                        { 3, 6, 7, 9 } };
    printLines(search(matrix2, 6));

    int[][] matrix3 = { { 2, 2, 3, 5 },
                        { 3, 4, 6, 6 },
                        { 3, 5, 6, 6 },
                        { 3, 6, 6, 9 } };
    printLines(search(matrix3, 6));

    int[][] matrix4 = { { 6, 6, 6, 6 },
                        { 6, 6, 6, 6 },
                        { 6, 6, 6, 6 },
                        { 6, 6, 6, 6 } };
    printLines(search(matrix4, 6));
  }
}
