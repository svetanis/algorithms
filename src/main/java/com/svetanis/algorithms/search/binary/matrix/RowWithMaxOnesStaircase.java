package com.svetanis.algorithms.search.binary.matrix;

import static com.svetanis.algorithms.search.binary.frequency.FirstOccurrenceBinaryRecursive.firstOccurrence;

// Row with the Most 1s, staircase walk (no LeetCode number)

// Given an n x m grid of 0s and 1s, each row all 0s and then all 1s,
// return the index of the row holding the most 1s -- the first such row
// on a tie. A grid with no 1 at all returns -1.

// Keep one column pointer, first: the column just left of the leftmost 1
// seen so far. Row 0's first 1 comes from a binary search; when row 0 has
// no 1, the pointer starts at the last column. Each later row is read at
// the pointer. A 1 there means this row has more 1s than any row above
// it: it becomes the answer, and the pointer steps left while it keeps
// reading 1s. A 0 there means the row cannot beat the best, and the
// pointer stays. The pointer only moves left, so the whole walk is at
// most m steps left plus one read per row.

// Time: O(n + m) -- plus O(log m) for row 0's search
// Space: O(log m) -- firstOccurrence recurses once per halving

// Siblings:
//   RowWithMaxOnesBinary -- the same answer by a binary search in each row
//     that can beat the best, O(n log m).
//   LeftmostColumn (1428) -- the same rows, asking for the leftmost column
//     that holds a 1: the pointer here ends one left of it.
//   frequency.FirstOccurrenceBinaryRecursive -- the search both files call,
//     with k = 1.

public final class RowWithMaxOnesStaircase {

  public static int findRow(int[][] matrix) {
    int n = matrix.length;
    int m = matrix[0].length;

    // the firstOccurrence() returns index of first 1 in row 0
    int first = firstOccurrence(matrix[0], 0, m - 1, 1); // SEARCH row 0 for its first 1

    // if 1 is not present in the first row
    if (first == -1) {
      first = m; // NONE: the 1s would start past the last column
    }
    first = first - 1; // START: the column just left of the leftmost 1 so far

    int index = 0;
    for (int i = 1; i < n; ++i) {
      // move left until 0 is found
      while (first >= 0 && matrix[i][first] == 1) { // TEST: row i has a 1 further left?
        first = first - 1; // LEFT
        index = i; // KEEP row i: it now has the most 1s
      }
    }
    return first == m - 1 ? -1 : index; // REPORT: the pointer never moved, so no row holds a 1
  }

  public static void main(String[] args) {
    int[][] matrix = { { 0, 0, 0, 1 },
                       { 0, 1, 1, 1 },
                       { 1, 1, 1, 1 },
                       { 0, 0, 0, 0 } };
    System.out.println(findRow(matrix)); // 2
  }
}