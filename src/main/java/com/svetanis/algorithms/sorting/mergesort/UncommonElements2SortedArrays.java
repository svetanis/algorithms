package com.svetanis.algorithms.sorting.mergesort;

import java.util.ArrayList;
import java.util.List;

// Elements in exactly one of two sorted arrays (GeeksforGeeks; no LeetCode number)
//
// Input: two arrays a1 and a2, each sorted in increasing order with distinct values. Returns the
// values that are in one array but not the other, in sorted order.
//
// The one idea: i points at the smallest value of a1 not yet looked at and j at the smallest of
// a2. If a1[i] is smaller than a2[j], it cannot be in a2 (everything left in a2 is at least
// a2[j]), so it belongs in the answer, and it is the smallest value still to be decided, so
// adding it now keeps the answer sorted. The same for a2[j] smaller. Equal fronts are in both:
// skip both. When one array runs out, everything left in the other is in the answer.
//
// Time: O(n + m) -- each index only moves right.
// Space: O(1) -- two indices; the returned list is the output.
//
// Siblings: NonCrooks -- the same walk, counting instead of listing.

public final class UncommonElements2SortedArrays {

  public static List<Integer> uncommon(int[] a1, int[] a2) {
    int n = a1.length;
    int m = a2.length;
    int i = 0, j = 0;

    List<Integer> list = new ArrayList<>();
    while (i < n && j < m) {
      if (a1[i] < a2[j]) { // TAKE a1[i]: it is in a1 only
        list.add(a1[i++]);
      } else if (a2[j] < a1[i]) { // TAKE a2[j]: it is in a2 only
        list.add(a2[j++]);
      } else { // SKIP: in both arrays
        i++;
        j++;
      }
    }

    while (i < n) { // DRAIN: what is left of a1 is not in a2
      list.add(a1[i++]);
    }
    while (j < m) { // DRAIN: what is left of a2 is not in a1
      list.add(a2[j++]);
    }
    return list; // RETURN
  }

  public static void main(String[] args) {
    int[] a1 = { 10, 20, 30 };
    int[] a2 = { 20, 25, 30, 40, 50 };
    System.out.println(uncommon(a1, a2)); // [10, 25, 40, 50]
  }
}
