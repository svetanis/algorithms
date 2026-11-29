package com.svetanis.algorithms.search.binary.frequency;

import java.util.Optional;

import com.svetanis.algorithms.intervals.Interval;

// Number Range, iterative (no LeetCode number)

// Given an array of numbers sorted in ascending order and a number x,
// return the range of x: the first and the last index holding it, as
// an Interval [first, last], or an empty Optional when x is absent.

// One loop does both ends, chosen by the flag maxIndex. It keeps
// left <= right and reads one box at a time: bigger than x, look left;
// smaller, look right; equal, remember mid in index, then keep looking
// -- right for the last copy, left for the first. The last copy
// remembered is the end being looked for. The second search runs only
// when the first found a copy.

// Time: O(log n) -- two binary searches
// Space: O(1)

// Siblings:
//   NumberRangeRecursive -- the recursive twin: the same Interval from
//     the recursive first / last searches, which sort the array first.
//   FirstAndLastOccurrence34 (34) -- the same pair as an int[], with a
//     lower-bound search run for x and for x + 1.
//   FirstOccurrenceBinaryIterative, LastOccurrenceBinaryIterative -- the
//     two halves of this loop, one file each.

public final class NumberRangeIterative {

  public static Optional<Interval> search(int[] a, int x) {
    int n = a.length;
    int first = search(a, 0, n - 1, x, false); // SEARCH: the first x, or -1
    if (first != -1) { // TEST: present?
      int last = search(a, 0, n - 1, x, true); // SEARCH: the last x
      return Optional.of(new Interval(first, last)); // REPORT
    }
    return Optional.empty(); // REPORT: absent
  }

  private static int search(int[] a, int left, int right, int k, boolean maxIndex) {
    int index = -1; // no copy seen yet
    while (left <= right) { // SEARCH: the first or the last copy of k
      int mid = left + (right - left) / 2;
      if (k < a[mid]) {
        right = mid - 1; // too big: look left
      } else if (k > a[mid]) {
        left = mid + 1; // too small: look right
      } else { // FOUND: a[mid] == k -- remember it
        index = mid;
        if (maxIndex) {
          left = mid + 1; // and look right for a later one
        } else {
          right = mid - 1; // and look left for an earlier one
        }
      }
    }
    return index; // REPORT: the copy furthest in the chosen direction, or -1
  }

  public static void main(String[] args) {
    int[] a = { 4, 6, 6, 6, 9 };
    System.out.println(search(a, 6)); // Optional[[1, 3]]

    int[] a1 = { 1, 3, 8, 10, 15 };
    System.out.println(search(a1, 10)); // Optional[[3, 3]]
    System.out.println(search(a1, 12)); // Optional.empty
  }
}