package com.svetanis.algorithms.sorting.mergesort;

import java.util.Arrays;

// Merge two sorted arrays in place (GeeksforGeeks; no LeetCode number)
//
// Input: two arrays a1 and a2, each sorted in non-decreasing order; either may be empty. Changes
// them so that a1 holds the n smallest numbers of both and a2 the m largest, each still sorted.
// Neither array changes length and no third array is made.
//
// The one idea: take the numbers of a2 from the largest down. Number x = a2[i] belongs in a1 only
// if it is smaller than a1's last number. If so, a1's last number is set aside, the numbers of a1
// bigger than x slide one place right, x drops into the gap, and the number set aside takes x's
// place in a2. a1 keeps its n smallest. a2 stays sorted: the number set aside is larger than x,
// so larger than everything left of x's old place, and the earlier steps already left every
// number of a1 no larger than a2[i + 1], so it is no larger than the number to its right.
//
// Time: O(n * m) -- each number of a2 may slide up to n numbers of a1.
// Space: O(1) -- one saved number.
//
// Siblings: Merge2SortedArrays -- the same merge into a new array, O(n + m).

public final class Merge2SortedArraysInPlace {

  public static void merge(int[] a1, int[] a2) {
    int n = a1.length;
    int m = a2.length;
    if (n == 0) { // NOTHING to place: a1 has no room, and a2 is already sorted
      return;
    }

    for (int i = m - 1; i >= 0; i--) { // WALK a2 from its largest
      int last = a1[n - 1]; // SET ASIDE a1's largest
      int j = n - 2;
      while (j >= 0 && a1[j] > a2[i]) { // SLIDE the numbers bigger than a2[i] one place right
        a1[j + 1] = a1[j];
        j--;
      }

      if (j != n - 2 || last > a2[i]) { // a2[i] is smaller than a1's largest, so it goes into a1
        a1[j + 1] = a2[i]; // DROP into the gap
        a2[i] = last; // SWAP: the number set aside takes its place in a2
      }
    }
  }

  public static void main(String[] args) {
    int[] a1 = { 1, 5, 9, 10, 15, 20 };
    int[] a2 = { 2, 3, 8, 13 };
    merge(a1, a2);
    System.out.println(Arrays.toString(a1)); // [1, 2, 3, 5, 8, 9]
    System.out.println(Arrays.toString(a2)); // [10, 13, 15, 20]

    int[] a3 = { 5, 6 };
    int[] a4 = { 1, 2, 3 };
    merge(a3, a4);
    System.out.println(Arrays.toString(a3)); // [1, 2]
    System.out.println(Arrays.toString(a4)); // [3, 5, 6]
  }
}
