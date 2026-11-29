package com.svetanis.algorithms.search.binary.frequency;

// Count Occurrences of a Value, by one branching search (no LeetCode number)

// Given a sorted array of integers and a value x, return how many times
// x appears.

// An ordinary binary search for x, changed in one place. When mid holds
// something other than x, only one half can hold copies, so the search
// goes there as usual. When mid holds x, copies can sit on both sides,
// so it counts mid and searches both halves, adding up what they find.
// An empty range holds no copy and counts 0.
// Each copy found costs its own call plus up to two searches that come
// back empty, so the work grows with the count as well as with log n.

// Time: O(log n + c), c the number of copies of x -- all-equal input
//   visits every box: O(n)
// Space: O(log n) -- the recursion depth

// Siblings:
//   FrequencyGivenElementCountOccurrence -- the same count as
//     last - first + 1: two searches, whatever the count.

public final class FrequencyGivenElementModifiedBinary {

  public static int search(int[] a, int x) {
    int n = a.length;
    return search(a, 0, n - 1, x);
  }

  private static int search(int[] a, int start, int end, int x) {
    int count = 0; // EMPTY: a range with no boxes counts 0

    if (start <= end) {
      int mid = start + (end - start) / 2;

      if (a[mid] == x) { // FOUND: count mid, then both halves
        int left = search(a, start, mid - 1, x);
        int right = search(a, mid + 1, end, x);
        count = 1 + left + right;
      } else if (x <= a[mid]) {
        count = search(a, start, mid - 1, x); // too big: look left
      } else {
        count = search(a, mid + 1, end, x); // too small: look right
      }
    }
    return count; // REPORT: copies in a[start .. end]
  }

  public static void main(String[] args) {
    int[] a = { 1, 3, 3, 5, 5, 6, 7, 7, 9, 9 };
    System.out.println(search(a, 9)); // 2
    System.out.println(search(a, 4)); // 0
  }
}