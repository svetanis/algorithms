package com.svetanis.algorithms.search.binary.frequency;

import static com.svetanis.algorithms.search.binary.frequency.FirstOccurrenceBinaryRecursive.firstOccurrence;
import static com.svetanis.algorithms.search.binary.frequency.LastOccurrenceBinaryRecursive.lastOccurrence;

import java.util.List;

// Count Occurrences of a Value, by first and last index (no LeetCode number)

// Given a sorted array of integers and a value x, return how many times
// x appears. The List overload copies the list into an int[] first.

// Every copy of x sits in one run, from its first index to its last, so
// the count is last - first + 1 -- two binary searches, no scan of the
// run. Both searches come from the recursive siblings, which ask of mid
// "is this the first x?" and "is this the last x?". When neither finds
// one, x is absent and the count is 0.

// Time: O(n log n) -- each helper sorts the array before it searches;
//   the two searches alone are O(log n). The List overload adds an
//   O(n) copy.
// Space: O(log n) -- the sort's stack, and the recursion

// Siblings:
//   FrequencyGivenElementModifiedBinary -- the same count with one
//     search that, on a match, recurses into both halves.
//   NumberRangeRecursive -- the same two calls, reported as the range
//     [first, last] instead of its length.
//   FirstAndLastOccurrence34 (34) -- the same two indices with a
//     lower-bound search run for x and for x + 1.

public final class FrequencyGivenElementCountOccurrence {

  public static int count(List<Integer> list, int x) {
    return count(list.stream().mapToInt(Integer::intValue).toArray(), x);
  }

  public static int count(int[] a, int x) {
    int first = firstOccurrence(a, x); // SEARCH: the first x, or -1
    int last = lastOccurrence(a, x); // SEARCH: the last x, or -1
    if (first == -1 && last == -1) { // TEST: absent
      return 0;
    } else if (first == last) { // one copy -- the same as last - first + 1
      return 1;
    } else {
      return last - first + 1; // REPORT: the length of the run
    }
  }

  public static void main(String[] args) {
    int[] a = { 1, 3, 3, 5, 5, 5, 6, 7, 7, 9, 9 };
    System.out.println(count(a, 5)); // 3

    int[] a1 = { 2, 2, 3, 5, 6 };
    System.out.println(count(a1, 2)); // 2
    System.out.println(count(a1, 4)); // 0
  }
}