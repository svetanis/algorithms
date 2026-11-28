package com.svetanis.algorithms.search.binary.matrix;

import static com.svetanis.algorithms.search.binary.frequency.FirstOccurrenceBinaryRecursive.firstOccurrence;

// Row with the Most 1s, binary search per row (no LeetCode number)

// Given an n x m grid of 0s and 1s, each row all 0s and then all 1s,
// return the index of the row holding the most 1s -- the first such row
// on a tie. A grid with no 1 at all returns -1.

// A row's 1s are counted by finding its first 1 with a binary search over
// the sorted row: it has m - first of them. But most rows need no search
// at all. If the best row so far has max 1s, a row beats it only when it
// also holds a 1 one column further left, at m - max - 1 -- one cell
// read. Only a row that passes that test is searched, and only over
// [0, m - max - 1], where its first 1 must be.

// Time: O(n log m) -- at most one search per row
// Space: O(log m) -- firstOccurrence recurses once per halving

// Siblings:
//   RowWithMaxOnesStaircase -- the same answer with no search after row 0:
//     a column pointer that only moves left, O(n + m).
//   LeftmostColumn (1428) -- the same rows, asking for the leftmost column
//     that holds a 1.
//   frequency.FirstOccurrenceBinaryRecursive -- the search both files call,
//     with k = 1.

public final class RowWithMaxOnesBinary {

  public static int findRow(int[][] matrix) {
    int n = matrix.length;
    int m = matrix[0].length;

    int index = 0;
    int max = 0; // ones in the best row so far: 0 until a row with a 1 is seen

    // traverse for each row and
    // count number of 1s by finding the index of first 1
    for (int i = 0; i < n; ++i) {
      // count 1s in this row only if
      // this row has more 1s than max so far
      if (max < m && matrix[i][m - max - 1] == 1) { // TEST: a 1 just left of the best row's first 1?
        int first = firstOccurrence(matrix[i], 0, m - max - 1, 1); // SEARCH: row i's first 1
        max = m - first; // COUNT: the 1s run from first to the end
        index = i; // KEEP row i
      }
    }
    return max == 0 ? -1 : index; // REPORT: -1 when no row holds a 1
  }

  public static void main(String[] args) {
    int[][] matrix = { { 0, 0, 0, 1 },
                       { 0, 1, 1, 1 },
                       { 1, 1, 1, 1 },
                       { 0, 0, 0, 0 } };
    System.out.println(findRow(matrix)); // 2
  }
}