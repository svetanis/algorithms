package com.svetanis.algorithms.sorting.mergesort;

import java.util.Arrays;

// Alternate merge (GeeksforGeeks; no LeetCode number)
//
// Input: two int arrays a1 and a2, sorted or not. Returns a new array that takes one number from
// a1, then one from a2, then one from a1 again, and so on; when one array runs out, the rest of
// the other follows in its own order.
//
// The one idea: i points at the next number of a1 not yet written and j at the next number of a2
// not yet written. While both arrays have a number left, one round writes a1[i] then a2[j] and
// moves both on. Then whichever array still has numbers is copied across. No number is compared
// with another, so the arrays need not be sorted.
//
// Time: O(n + m) -- every number is written once.
// Space: O(n + m) -- the returned array.
//
// Siblings: Merge2SortedArrays -- the same two-index walk, but it compares the fronts so the
// result is sorted.

public final class AlternateMerge {

  public static int[] merge(int[] a1, int[] a2) {
    int n = a1.length;
    int m = a2.length;

    int[] a = new int[n + m]; // RESULT: room for every number of both arrays
    int i = 0;
    int j = 0;
    int k = 0;
    while (i < n && j < m) { // ROUND: both arrays still have a number
      a[k++] = a1[i++]; // TAKE from a1
      a[k++] = a2[j++]; // TAKE from a2
    }

    while (i < n) { // DRAIN: a2 ran out first
      a[k++] = a1[i++];
    }

    while (j < m) { // DRAIN: a1 ran out first
      a[k++] = a2[j++];
    }
    return a; // RETURN
  }

  public static void main(String[] args) {
    int[] a1 = { 1, 3, 5, 7, 9, 11 };
    int[] a2 = { 2, 4, 6, 8 };
    System.out.println(Arrays.toString(merge(a1, a2))); // [1, 2, 3, 4, 5, 6, 7, 8, 9, 11]

    int[] a3 = { 1, 2 };
    int[] a4 = { 10, 20, 30, 40 };
    System.out.println(Arrays.toString(merge(a3, a4))); // [1, 10, 2, 20, 30, 40]
  }
}
