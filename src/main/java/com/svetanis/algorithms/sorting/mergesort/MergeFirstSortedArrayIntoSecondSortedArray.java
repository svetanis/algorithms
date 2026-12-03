package com.svetanis.algorithms.sorting.mergesort;

import static java.lang.Integer.MAX_VALUE;

import java.util.Arrays;

// Merge a sorted array into the spare room of another (GeeksforGeeks; no LeetCode number)
//
// Input: two sorted arrays. larger holds its real numbers first and then m spare slots (any
// values, here MAX_VALUE) at the end, where m is the length of smaller. So the real numbers of
// larger are the first n - m slots. Returns larger, with the numbers of both arrays now in
// sorted order.
//
// The one idea: fill larger from its far end, largest first. i points at the largest real number
// of larger not yet moved, j at the largest number of smaller not yet placed, and k at the
// next slot to fill, counting down from the last slot. The larger of the two fronts goes into slot
// k. Writing from the back never overwrites a number still to be read: while smaller has a number
// left, k = i + j + 1, which is past i. When smaller is used up the rest of larger is already
// where it belongs.
//
// Time: O(n) -- every slot is written once.
// Space: O(1) -- three indices; the merge happens inside larger.
//
// Siblings: MergeFirstSortedArrayIntoSecondSortedArray88 (88) -- the same merge with the count of
// real numbers passed in as m, so the spare slots hold nothing special.

public final class MergeFirstSortedArrayIntoSecondSortedArray {

  public static int[] merge(int[] larger, int[] smaller) {
    int n = larger.length;
    int m = smaller.length;

    int i = n - m - 1; // largest real number of larger, not yet moved
    int j = m - 1; // largest number of smaller, not yet placed
    int k = n - 1; // next slot to fill, from the back

    while (j >= 0) { // STOP: smaller is used up, the rest of larger is in place
      if (i >= 0 && larger[i] > smaller[j]) { // TAKE the larger front
        larger[k] = larger[i--];
      } else {
        larger[k] = smaller[j--];
      }
      k--;
    }
    return larger;
  }

  public static void main(String[] args) {
    int[] smaller = { 1, 3, 5 };
    int[] larger = { 2, 4, 6, MAX_VALUE, MAX_VALUE, MAX_VALUE };
    System.out.println(Arrays.toString(merge(larger, smaller))); // [1, 2, 3, 4, 5, 6]

    int[] small = { 2 };
    int[] large = { -4, -3, 0, MAX_VALUE };
    System.out.println(Arrays.toString(merge(large, small))); // [-4, -3, 0, 2]

    int[] one = { 1 };
    int[] many = { 5, 6, 7, MAX_VALUE };
    System.out.println(Arrays.toString(merge(many, one))); // [1, 5, 6, 7]
  }
}
