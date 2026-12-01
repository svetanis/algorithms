package com.svetanis.algorithms.sorting.mergesort.union;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Union of two unsorted arrays, by hashing (GeeksforGeeks; no LeetCode number)
//
// Input: two int arrays a1 and a2, unsorted, repeats allowed. Returns every value that is in
// either array, once, in the iteration order of a hash set (not sorted).
//
// The one idea: a hash set holds each value once, whatever the number of times it is added. Add
// every number of both arrays; the set is then the union.
//
// Time: O(n + m) -- n + m insertions, each constant on average.
// Space: O(n + m) -- the set and the returned list.
//
// Siblings: UnionSorted -- sorted arrays, one two-pointer pass, sorted output; UnionUnsortedBinary
// -- sorts the shorter array and binary-searches it.

public final class UnionUnsortedHashing {

  public static List<Integer> union(int[] a1, int[] a2) {
    int n = a1.length;
    int m = a2.length;
    Set<Integer> set = new HashSet<>();

    for (int i = 0; i < n; i++) { // ADD every number of a1
      set.add(a1[i]);
    }

    for (int i = 0; i < m; i++) { // ADD every number of a2
      set.add(a2[i]);
    }
    return new ArrayList<>(set); // RETURN
  }

  public static void main(String[] args) {
    int[] a1 = { 7, 1, 5, 2, 3, 6 };
    int[] a2 = { 3, 8, 6, 20, 7 };

    System.out.println(union(a1, a2)); // [1, 2, 3, 20, 5, 6, 7, 8]
  }
}