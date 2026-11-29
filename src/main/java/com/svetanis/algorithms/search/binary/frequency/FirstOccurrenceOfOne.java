package com.svetanis.algorithms.search.binary.frequency;

import java.util.Optional;

// First 1 in a Sorted Binary Array (no LeetCode number)

// Given an array of 0s and 1s sorted so that every 0 comes before every
// 1, return the index of the first 1, or an empty Optional when there
// is no 1. As the code assumes: either part may be empty, and nothing
// checks the order.

// The boxes are the indices. "a[mid] is 1" reads F F F T T T, and it
// flips only once because every 0 comes before every 1. The loop asks
// of mid: "is this the first 1?" It is when a[mid] is 1 and either mid
// is index 0 or the box before it holds a 0. Otherwise a 1 at mid means
// the first 1 is further left, and a 0 means it is further right. The
// range empties only when there is no 1.

// Time: O(log n)
// Space: O(1)

// Siblings:
//   CountZeros -- the mirror: 1s first, then 0s; finds the first 0 the
//     same way, recursively, and returns how many 0s follow.
//   FirstOccurrenceBinaryRecursive -- its four-argument search asked for
//     k = 1 is the same question; search.binary.matrix.RowWithMaxOnesBinary
//     and RowWithMaxOnesStaircase use it that way on each row of a matrix.

public final class FirstOccurrenceOfOne {

  public static Optional<Integer> firstOccurrence(int[] a) {
    int n = a.length;
    return firstOccurrence(a, 0, n - 1);
  }

  public static Optional<Integer> firstOccurrence(int[] a, int left, int right) {
    while (left <= right) { // SEARCH: the first 1
      int mid = left + (right - left) / 2;
      if ((mid == 0 || a[mid - 1] == 0) && a[mid] == 1) { // FOUND: a 1 with a 0, or nothing, before it
        return Optional.of(mid);
      } else if (a[mid] == 1) {
        right = mid - 1; // a 1, but not the first: look left
      } else {
        left = mid + 1; // a 0: the first 1 is to the right
      }
    }
    return Optional.empty(); // REPORT: no 1 at all
  }

  public static void main(String[] args) {
    int[] a = { 0, 0, 0, 0, 0, 0, 1, 1, 1, 1 };
    System.out.println(firstOccurrence(a)); // Optional[6]

    int[] a1 = { 0, 0, 0 };
    System.out.println(firstOccurrence(a1)); // Optional.empty
  }
}
