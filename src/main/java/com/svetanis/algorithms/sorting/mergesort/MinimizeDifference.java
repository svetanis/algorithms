package com.svetanis.algorithms.sorting.mergesort;

import static java.lang.Math.abs;
import static java.lang.Math.max;
import static java.lang.Math.min;

// Minimise the spread of a triple from three sorted arrays (GeeksforGeeks; no LeetCode number)
//
// Input: three non-empty arrays a, b and c, each sorted in non-decreasing order, not necessarily
// of the same length. Returns the smallest possible |max(x, y, z) - min(x, y, z)| over one number
// x from a, one y from b and one z from c.
//
// The one idea: i, j and k point at one number in each array, starting at the last number of each.
// That triple has a spread, the largest of the three minus the smallest. Call the largest number
// x. Pair x with anything further left in the other two arrays and the largest is still x while
// the smallest can only get smaller, so the spread is no better than this triple's. So x has
// nothing more to offer: record the spread and move x's pointer one place left (on a tie, the
// first of a, b, c). Stop when a pointer falls off the front: no new triple exists.
//
// Time: O(n + m + p) -- each step moves one pointer left, and none ever moves right.
// Space: O(1) -- three indices and the best spread.

public final class MinimizeDifference {

  public static int minimize(int[] a, int[] b, int[] c) {
    int i = a.length - 1;
    int j = b.length - 1;
    int k = c.length - 1;

    int min = minDiff(a[i], b[j], c[k]); // BEST so far: the triple of the three last numbers
    while (i != -1 && j != -1 && k != -1) { // STOP: one array has no number left
      int diff = minDiff(a[i], b[j], c[k]);
      min = min(min, diff); // RECORD the spread of this triple
      int max = max(a[i], max(b[j], c[k]));
      if (a[i] == max) { // MOVE the pointer that holds the largest number
        i--;
      } else if (b[j] == max) {
        j--;
      } else {
        k--;
      }
    }
    return min;
  }

  // largest of the three minus the smallest
  private static int minDiff(int a, int b, int c) {
    int max = max(a, max(b, c));
    int min = min(a, min(b, c));
    return abs(max - min);
  }

  public static void main(String[] args) {
    int[] a = { 4, 5, 8, 10, 11 };
    int[] b = { 6, 9, 11 };
    int[] c = { 2, 3, 6, 16 };
    System.out.println(minimize(a, b, c)); // 1

    int[] d = { 5, 8, 10, 15 };
    int[] e = { 6, 9, 15, 78, 89 };
    int[] f = { 2, 3, 6, 6, 8, 8, 10 };
    System.out.println(minimize(d, e, f)); // 1
  }
}
