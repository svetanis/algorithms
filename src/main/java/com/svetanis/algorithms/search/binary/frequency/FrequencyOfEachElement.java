package com.svetanis.algorithms.search.binary.frequency;

import java.util.Arrays;

// Frequency of Each Element in a Sorted Array (no LeetCode number)

// Given a sorted array of positive integers whose largest value M is
// much smaller than its length n, count how many times each value
// appears. Returns f with f[v] = the count of v, for v in 0 .. M. As the
// code assumes: the array is not empty -- the size of f is read from
// its last element -- and no value is negative; a 0 is counted in f[0].

// Look at the two ends of a range. Because the array is sorted, equal
// ends mean every box between them holds that same value, so the whole
// range is counted in one step: high - low + 1 copies. Unequal ends
// mean the range holds at least two values; split it in half and ask
// each half the same question. Only ranges that straddle the border
// between two values are ever split, and each border is crossed by at
// most one range per level of halving.

// Time: O(m log n), m the number of distinct values -- plus O(M) to
//   fill f with zeros
// Space: O(M) for f, and O(log n) for the recursion

// Siblings:
//   FrequencyGivenElementCountOccurrence -- one value's count, as
//     last index - first index + 1.
//   FrequencyGivenElementModifiedBinary -- one value's count, by a
//     search that branches into both halves on a match.

public final class FrequencyOfEachElement {

  public static int[] frequency(int[] a) {
    int n = a.length;
    int high = n - 1;
    int[] f = new int[a[high] + 1]; // one counter per value 0 .. M
    binary(a, 0, high, f);
    return f; // REPORT
  }

  private static void binary(int[] a, int low, int high, int[] f) {
    if (a[low] == a[high]) { // TEST: equal ends -- one value fills the range
      f[a[low]] += high - low + 1; // T: count the whole range at once
    } else {
      int mid = low + (high - low) / 2; // F: two values or more -- split
      binary(a, low, mid, f);
      binary(a, mid + 1, high, f);
    }
  }

  public static void main(String[] args) {
    int[] a = { 1, 1, 1, 2, 3, 3, 5, 5, 8, 8, 8, 9, 9, 10 };
    System.out.println(Arrays.toString(frequency(a)));
    // [0, 3, 1, 2, 0, 2, 0, 0, 3, 2, 1] -- f[1] = 3, f[8] = 3, f[10] = 1
  }
}