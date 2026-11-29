package com.svetanis.algorithms.search.binary.frequency;

import static java.util.Arrays.sort;

import java.util.Optional;

// First Occurrence after Sorting, iterative (no LeetCode number)

// Given an array of integers in any order and a value k, sort the array
// and return the index of the first k in the sorted order, or an empty
// Optional when k is absent. As the code assumes: the sort happens in
// place, so the caller's array comes back sorted.

// The boxes are the indices of the sorted array. The loop keeps
// left <= right and reads one box at a time. Bigger than k: look left.
// Smaller: look right. Equal: mid is a copy, maybe not the first, so
// remember it in index and keep looking left. The last copy remembered
// is the first one; if none was ever seen, index is still -1.

// Time: O(n log n) -- the sort; the search after it is O(log n)
// Space: O(log n) -- the sort's stack; the search itself is O(1)

// Siblings:
//   FirstOccurrenceBinaryRecursive -- the recursive twin: sorts the same
//     way, then asks of mid "is this the first copy?" and returns -1.
//   LastOccurrenceBinaryIterative -- the mirror: on equal it remembers
//     and looks right.
//   FirstOccurrence -- this loop alone, on a list already sorted.

public final class FirstOccurrenceBinaryIterative {

  public static Optional<Integer> firstOccurrence(int[] a, int k) {
    sort(a); // SORT: in place -- the caller's array changes
    return firstOccurrence(a, 0, a.length - 1, k);
  }

  private static Optional<Integer> firstOccurrence(int[] a, int left, int right, int k) {
    int index = -1; // no copy seen yet
    while (left <= right) { // SEARCH: the first copy of k
      int mid = left + (right - left) / 2;
      if (k < a[mid]) {
        right = mid - 1; // too big: look left
      } else if (k > a[mid]) {
        left = mid + 1; // too small: look right
      } else { // FOUND: a[mid] == k -- remember it
        index = mid;
        right = mid - 1; // and look left for an earlier one
      }
    }
    return index != -1 ? Optional.of(index) : Optional.empty(); // REPORT: the leftmost copy seen
  }

  public static void main(String[] args) {
    int[] a = { 1, 30, 40, 50, 60, 70, 23, 20 };
    // sorted: { 1, 20, 23, 30, 40, 50, 60, 70 }
    System.out.println(firstOccurrence(a, 23)); // Optional[2]

    int[] a1 = { 1, 30, 40, 50, 60, 70, 23, 20 };
    System.out.println(firstOccurrence(a1, 70)); // Optional[7] -- the last index

    int[] a2 = { 5, 1, 5, 5 };
    System.out.println(firstOccurrence(a2, 5)); // Optional[1] -- sorted: { 1, 5, 5, 5 }
    System.out.println(firstOccurrence(a2, 4)); // Optional.empty
  }
}