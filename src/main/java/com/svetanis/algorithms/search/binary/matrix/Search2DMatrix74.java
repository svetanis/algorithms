package com.svetanis.algorithms.search.binary.matrix;

// 74. Search a 2D Matrix

// Given an n x m grid whose rows are each sorted ascending, and where each
// row starts above where the previous one ended, return whether target
// is in it.

// Read row by row, the grid is one sorted array of n * m boxes with line
// breaks in it. Box i sits at row i / m, column i % m -- m, the column
// count, in both. Then it is the boundary search: "is this box >= target?"
// reads F F F T T T, the loop converges on the first T (or on the last
// box when there is none), and the last line checks whether that box
// holds target.

// Time: O(log(n * m))
// Space: O(1)

// Siblings:
//   SortedMatrixSaddlebackSearchSubmit (240) -- rows and columns sorted,
//     with no link between one row's end and the next row's start, so the
//     grid cannot be read as one array: a walk from a corner, O(n + m).

public final class Search2DMatrix74 {

  public static boolean search(int[][] matrix, int target) {
    int n = matrix.length; // number of rows
    int m = matrix[0].length; // number of columns
    int left = 0;
    int right = n * m - 1;

    while (left < right) { // SEARCH: the first box >= target
      int mid = left + (right - left) / 2;
      // map mid index to 2D position in matrix
      int x = mid / m, y = mid % m; // ADDRESS: m, the column count, in both
      if (matrix[x][y] >= target) { // TEST
        right = mid; // T: keep mid
      } else {
        left = mid + 1; // F: drop mid
      }
    }
    // left should point to the target element
    return matrix[left / m][left % m] == target; // CHECK: the box found may hold something else
  }

  public static void main(String[] args) {
    int[][] matrix = { //
        { 1, 3, 5, 7 }, //
        { 10, 11, 16, 20 }, //
        { 23, 30, 34, 60 } };//
    System.out.println(search(matrix, 3)); // true
    System.out.println(search(matrix, 13)); // false
  }
}
