package com.svetanis.algorithms.sorting.mergesort.union;

import static com.svetanis.algorithms.search.binary.BinarySearchRecursive.isBinary;
import static java.util.Arrays.sort;

import java.util.ArrayList;
import java.util.List;

// Union of two unsorted arrays, by binary search (GeeksforGeeks; no LeetCode number)
//
// Input: two int arrays a1 and a2, unsorted, each holding distinct values (a value repeated
// inside the shorter array comes out repeated). Returns every value that is in either array,
// once: first all of the shorter array in sorted order, then the values of the longer array that
// are not in the shorter one, in the longer array's order. The shorter array is sorted in place.
//
// The one idea: every value of the shorter array is in the union, so write them all. A value of
// the longer array is new exactly when the shorter array does not hold it, and the shorter array,
// sorted, can be searched by binary search. Sorting the shorter array and searching it is cheaper
// than sorting the longer one.
//
// Time: O((n + m) log s) -- s is the length of the shorter array: sort it, then one binary search
//   of it per number of the longer array.
// Space: O(n + m) -- the returned list, plus O(log s) for the search.
//
// Siblings: UnionSorted -- both arrays already sorted, one two-pointer pass; UnionUnsortedHashing
// -- a hash set of both, no sorting.

public final class UnionUnsortedBinary {

  public static List<Integer> union(int[] a1, int[] a2) {
    int n = a1.length;
    int m = a2.length;
    int[] smaller = null, larger = null;
    List<Integer> list = new ArrayList<>();

    if (n < m) {
      sort(a1); // SORT the shorter array
      for (int i = 0; i < n; i++) { // WRITE all of it
        list.add(a1[i]);
      }
      smaller = a1;
      larger = a2;
    } else {
      sort(a2);
      for (int i = 0; i < m; i++) {
        list.add(a2[i]);
      }
      smaller = a2;
      larger = a1;
    }

    for (int i = 0; i < larger.length; ++i) {
      boolean one = (i == 0 || larger[i] != larger[i - 1]); // FIRST of a run of equal numbers
      boolean found = isBinary(smaller, 0, smaller.length - 1, larger[i]); // SEARCH: isBinary's end is the last index
      if (one && !found) { // WRITE: not in the shorter array
        list.add(larger[i]);
      }
    }
    return list; // RETURN
  }

  public static void main(String[] args) {
    int[] a1 = { 7, 1, 5, 2, 3, 6 };
    int[] a2 = { 3, 8, 6, 20, 7 };

    System.out.println(union(a1, a2)); // [3, 6, 7, 8, 20, 1, 5, 2]
  }
}