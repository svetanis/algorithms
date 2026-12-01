package com.svetanis.algorithms.sorting.mergesort.union;

import java.util.ArrayList;
import java.util.List;

// Union of two sorted arrays (GeeksforGeeks; no LeetCode number)
//
// Input: two arrays a1 and a2, each sorted in increasing order with distinct values (a value
// repeated inside one array comes out repeated). Returns every value that is in either array,
// once, in sorted order.
//
// The one idea: i points at the smallest value of a1 not yet written and j at the smallest of a2.
// The smaller front is the smallest value still to be written, so write it and move that index;
// on equal fronts write the value once and move both. When one array runs out, the rest of the
// other is written as it is.
//
// Time: O(n + m) -- each index only moves right.
// Space: O(1) -- two indices; the returned list is the output.
//
// Siblings: UnionUnsortedBinary -- for unsorted arrays, sorting the shorter and binary-searching it;
// UnionUnsortedHashing -- a hash set of both.

public final class UnionSorted {

  public static List<Integer> union(int[] a1, int[] a2) {
    int n = a1.length;
    int m = a2.length;
    List<Integer> list = new ArrayList<>();

    int i = 0, j = 0;
    while (i < n && j < m) {
      if (a1[i] < a2[j]) { // WRITE a1[i]: the smaller front
        list.add(a1[i]);
        i++;
      } else if (a2[j] < a1[i]) { // WRITE a2[j]: the smaller front
        list.add(a2[j]);
        j++;
      } else if (a1[i] == a2[j]) { // WRITE the shared value once, move both
        list.add(a1[i]);
        i++;
        j++;
      }
    }
    while (i < n) { // DRAIN: the rest of a1
      list.add(a1[i]);
      i++;
    }
    while (j < m) { // DRAIN: the rest of a2
      list.add(a2[j]);
      j++;
    }
    return list; // RETURN
  }

  public static void main(String[] args) {
    int[] a1 = { 1, 2, 4, 5, 6, 8 };
    int[] a2 = { 2, 3, 5, 7, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20 };
    System.out.println(union(a1, a2)); // [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20]
  }
}