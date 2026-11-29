package com.svetanis.algorithms.search.binary.frequency;

import java.util.Optional;

// Count the Zeros (no LeetCode number)

// Given an array of 1s and 0s that holds all its 1s first and all its
// 0s after them, return how many 0s it holds. As the code assumes:
// either part may be empty, the array may be empty, and nothing checks
// that the values are only 0s and 1s in that order.

// The boxes are the indices. "a[mid] is 0" reads F F F T T T across
// them -- false on the 1s, true from the first 0 on -- and it flips
// only once because every 1 comes before every 0. firstZero asks for
// the first T directly: mid is it when a[mid] is 0 and the box before
// it holds a 1, or mid is index 0. Otherwise a 1 at mid sends the
// search right, and a 0 that is not the first sends it left. Every 0
// sits from the first one to the end, so the count is n - first. An
// empty range means there is no 0 anywhere, and the count is 0.

// Time: O(log n) -- each call halves the range
// Space: O(log n) -- one stack frame per halving

// Siblings:
//   FirstOccurrenceOfOne -- the mirror: 0s first, then 1s, and it
//     returns the index of the first 1; the same test, in a loop.
//   search.binary.FirstTrue -- the same first-T search with no problem
//     attached: a list of booleans, false then true.

public final class CountZeros {

  public static int countZeros(int[] a) {
    int n = a.length;
    Optional<Integer> first = firstZero(a, 0, n - 1); // SEARCH: the index of the first 0
    if (first.isPresent()) {
      return n - first.get(); // REPORT: every box from the first 0 to the end
    }
    return 0; // REPORT: no 0 at all
  }

  private static Optional<Integer> firstZero(int[] a, int left, int right) {
    if (right < left) { // EMPTY: no first 0 in this range
      return Optional.empty();
    }
    int mid = left + (right - left) / 2;
    if ((mid == 0 || a[mid - 1] == 1) && a[mid] == 0) { // FOUND: a 0 with a 1, or nothing, before it
      return Optional.of(mid);
    }
    if (a[mid] == 1) { // TEST: a 1 at mid?
      return firstZero(a, mid + 1, right); // a 1: the first 0 is to the right
    } else {
      return firstZero(a, left, mid - 1); // a 0, but not the first: look left
    }
  }

  public static void main(String[] args) {
    int[] a = { 1, 1, 1, 0, 0, 0, 0, 0 };
    System.out.println(countZeros(a)); // 5

    int[] a1 = { 1, 1, 1 };
    System.out.println(countZeros(a1)); // 0 -- no 0 at all

    int[] a2 = { 0, 0 };
    System.out.println(countZeros(a2)); // 2 -- the first 0 is index 0
  }
}