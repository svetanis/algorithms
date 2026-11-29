package com.svetanis.algorithms.search.binary.frequency;

import static com.svetanis.algorithms.search.binary.frequency.FirstOccurrenceBinaryRecursive.firstOccurrence;
import static com.svetanis.algorithms.search.binary.frequency.LastOccurrenceBinaryRecursive.lastOccurrence;

import java.util.Optional;

import com.svetanis.algorithms.intervals.Interval;

// Number Range, recursive (no LeetCode number)

// Given an array of numbers sorted in ascending order and a number x,
// return the range of x: the first and the last index holding it, as
// an Interval [first, last], or an empty Optional when x is absent.
// The method is named count, and it returns the range.

// Two recursive searches from the sibling files: one asks of mid "is
// this the first x?", the other "is this the last x?". The second runs
// only when the first found a copy.

// Time: O(n log n) -- each helper sorts the array before it searches;
//   the two searches alone are O(log n)
// Space: O(log n) -- the sort's stack, and the recursion

// Siblings:
//   NumberRangeIterative -- the iterative twin: one loop for both ends,
//     chosen by a flag, with no sort.
//   FrequencyGivenElementCountOccurrence -- the same two calls, reported
//     as last - first + 1.
//   FirstAndLastOccurrence34 (34) -- the same pair as an int[].

public final class NumberRangeRecursive {

  public static Optional<Interval> count(int[] a, int x) {
    int first = firstOccurrence(a, x); // SEARCH: the first x, or -1
    if (first != -1) { // TEST: present?
      int last = lastOccurrence(a, x); // SEARCH: the last x
      return Optional.of(new Interval(first, last)); // REPORT
    }
    return Optional.empty(); // REPORT: absent
  }

  public static void main(String[] args) {
    int[] a = { 4, 6, 6, 6, 9 };
    System.out.println(count(a, 6)); // Optional[[1, 3]]

    int[] a1 = { 1, 3, 8, 10, 15 };
    System.out.println(count(a1, 10)); // Optional[[3, 3]]
    System.out.println(count(a1, 12)); // Optional.empty
  }
}