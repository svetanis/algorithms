package com.svetanis.algorithms.search.binary.matrix;

import java.util.Arrays;

// Search a Grid by Scanning Every Cell (no LeetCode number)

// Given an n x m grid of integers in any order, return { row, col } of
// the first cell holding x, reading row by row, or { -1, -1 } when x is
// absent or the grid has no cells.

// No search at all: read every cell in book order -- along a row, then
// back to the start of the next row -- and stop at the first x. It needs
// no sortedness, which is the point of keeping it beside the saddleback
// walks: they read at most n + m cells, but only because the grid is
// sorted both ways.

// Time: O(n * m) -- every cell, when x is absent
// Space: O(1)

// Siblings:
//   SortedMatrixSaddlebackSearch -- the same { row, col } answer on a grid
//     sorted both ways, by the corner walk in O(n + m). Its family:
//     ...Submit (240, a boolean), ...First, ...All, ...Count.

public final class SortedMatrixSearch {

  public static int[] search(int[][] matrix, int x) {
    int n = matrix.length; // number of rows

    if (n == 0 || matrix[0].length == 0) {
      return new int[] { -1, -1 }; // EMPTY: no cells to find x in
    }

    int m = matrix[0].length; // number of columns

    int row = 0; // START top-left
    int col = 0;
    while (row != n && col != m && x != matrix[row][col]) { // SCAN in book order until x
      ++col; // RIGHT
      if (row != n && col == m) {
        ++row; // NEXT row, from its first column
        col = 0;
      }
    }
    // the loop can only stop at row == n by running off the end.
    // (n, 0) is not a cell, so a caller that indexes with it throws --
    // report the same (-1, -1) the saddleback siblings use
    if (row == n) {
      return new int[] { -1, -1 }; // ABSENT
    }
    return new int[] { row, col }; // FOUND
  }

  public static void main(String[] args) {
    int[][] matrix = { //
        { 12, 2, 83, 5 }, //
        { 30, 14, 15, 16 }, //
        { 13, 5, 6, 81 }, //
        { 23, 6, 7, 19 } };//
    System.out.println(Arrays.toString(search(matrix, 6))); // [2, 2]
  }
}
