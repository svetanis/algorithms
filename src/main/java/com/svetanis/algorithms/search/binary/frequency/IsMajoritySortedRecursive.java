package com.svetanis.algorithms.search.binary.frequency;

import static com.svetanis.algorithms.search.binary.frequency.FirstOccurrenceBinaryRecursive.firstOccurrence;

// Is x a Majority in a Sorted Array -- the question of
// 1150. Check If a Number Is Majority Element in a Sorted Array

// Given an array sorted in ascending order and a value x, return true
// when x appears more than n / 2 times, n the length of the array.

// Every copy of x sits in one run, starting at its first index. A run
// longer than half the array still holds x n / 2 boxes after its start,
// and a shorter one has ended by then. So one binary search for the
// first x, then one look at the box n / 2 further on, answers it. An x
// that is absent is no majority.

// Time: O(n log n) -- firstOccurrence(a, x) sorts the array before it
//   searches; the search and the one look alone are O(log n)
// Space: O(log n) -- the sort's stack, and the recursion

// Siblings:
//   majority.IsMajoritySortedBinary (1150) -- the same idea, with an
//     iterative lower-bound search and no sort.
//   majority.IsMajoritySortedScan -- the same look n / 2 further on,
//     after a linear search for the first x.

public final class IsMajoritySortedRecursive {

  // PRECONDITION: a is sorted ascending, and nothing here checks it.
  public static boolean isMajority(int[] a, int x) {
    int n = a.length;

    int index = firstOccurrence(a, x); // SEARCH: the first x, or -1

    if (index == -1) { // TEST: absent -- no majority
      return false;
    }

    // x owns a run of equal values starting at index. If the slot n/2 further
    // on still holds x, that run is longer than half the array.
    return index + n / 2 < n && a[index + n / 2] == x; // REPORT: still x n / 2 boxes on?
  }

  public static void main(String[] args) {
    int[] a = { 1, 2, 3, 3, 3, 3, 10 };
    System.out.println(isMajority(a, 3)); // true -- 4 of 7

    int[] a1 = { 10, 100, 101, 101 };
    System.out.println(isMajority(a1, 101)); // false -- 2 of 4 is not more than half
  }
}