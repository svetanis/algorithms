package com.svetanis.algorithms.sorting.mergesort;

import static java.lang.Math.max;

// Max sum path in two sorted arrays (GeeksforGeeks; no LeetCode number)
//
// Input: two sorted arrays, each holding distinct values. They may share some values. A path
// starts at the first number of either array and walks right to the end of either array; it may
// jump to the other array only at a value both arrays hold. Returns the largest sum of a path.
// The sum is an int, so a total past 2^31 - 1 overflows.
//
// The one idea: two shared values cut both arrays into stretches. Between one shared value and the
// next, a path must take the whole stretch of a1 or the whole stretch of a2 -- it cannot switch in
// the middle -- and both choices end at the same shared value. So each stretch is an independent
// choice: keep the larger of the two stretch sums. Two indices walk the arrays in step, adding the
// smaller front to its own running sum (sum1 or sum2); on equal fronts the stretch is over, so
// add max(sum1, sum2) and the shared value itself to the answer and start the next stretch. After
// the last shared value, the two tails are one more stretch.
//
// Time: O(n + m) -- each index only moves right.
// Space: O(1) -- a few counters.
//
// Twin: LeetCode 1537, Get the Maximum Score, is this problem with a modulo and larger limits.

public final class MaxSumPathSortedArrays {

  public static int maxSumPath(int[] a1, int[] a2) {
    if (!isIntersect(a1, a2)) { // NO SHARED VALUE: the path stays in one array, take the larger sum
      return max(sum(a1), sum(a2));
    }

    int max = 0; // ANSWER: the sum of the stretches decided so far
    int i = 0, j = 0;
    int sum1 = 0, sum2 = 0; // the current stretch of a1, and of a2
    int n = a1.length;
    int m = a2.length;

    while (i < n && j < m) {
      if (a1[i] < a2[j]) { // WALK a1: its front is not shared
        sum1 += a1[i++];
      } else if (a2[j] < a1[i]) { // WALK a2: its front is not shared
        sum2 += a2[j++];
      } else { // a1[i] == a2[j]: a shared value ends the stretch
        max += max(sum1, sum2); // TAKE the better stretch
        sum1 = 0; // the next stretch starts empty
        sum2 = 0;
        while (i < n && j < m && a1[i] == a2[j]) { // TAKE the shared values themselves, once each
          max += a1[i];
          i++;
          j++;
        }
      }
    }

    while (i < n) { // DRAIN: the tail of a1 after the last shared value
      sum1 += a1[i++];
    }
    while (j < m) { // DRAIN: the tail of a2
      sum2 += a2[j++];
    }
    max += max(sum1, sum2); // TAKE the better tail
    return max;
  }

  private static int sum(int[] a) {
    int sum = 0;
    for (int number : a) {
      sum += number;
    }
    return sum;
  }

  // true when some value is in both arrays: one two-pointer pass
  private static boolean isIntersect(int[] a1, int[] a2) {
    int i = 0, j = 0;
    while (i < a1.length && j < a2.length) {
      if (a1[i] == a2[j]) {
        return true;
      } else if (a1[i] < a2[j]) {
        i++;
      } else {
        j++;
      }
    }
    return false;
  }

  public static void main(String[] args) {
    int[] a1 = { 2, 3, 7, 10, 12 };
    int[] a2 = { 1, 5, 7, 8 };
    System.out.println(maxSumPath(a1, a2)); // 35

    int[] a3 = { 10, 12 };
    int[] a4 = { 5, 7, 9 };
    System.out.println(maxSumPath(a3, a4)); // 22

    int[] a5 = { 2, 3, 7, 10, 12, 15, 30, 34 };
    int[] a6 = { 1, 5, 7, 8, 10, 15, 16, 19 };
    System.out.println(maxSumPath(a5, a6)); // 122
  }
}