package com.svetanis.algorithms.search.binary.frequency;

import static java.util.Arrays.sort;

// Last Occurrence after Sorting, recursive (no LeetCode number)

// Given an array of integers in any order and a value k, sort the array
// and return the index of the last k in the sorted order, or -1 when k
// is absent. As the code assumes: the sort happens in place, so the
// caller's array comes back sorted.

// The boxes are the indices of the sorted array. Each call asks of mid:
// "is this the last k?" It is when a[mid] == k and either mid is the
// right end of the range or the box after it is bigger than k. The
// right end is enough: right only ever moves left past boxes bigger
// than k, so whatever lies beyond it is bigger too. If mid is not the
// last k, a mid bigger than k sends the search left; anything else --
// smaller than k, or a k with another k after it -- sends it right.
// a[mid + 1] is read only when mid < right, so it never passes the end.
// An empty range means k is absent.

// Time: O(n log n) -- the sort; the search after it is O(log n)
// Space: O(log n) -- the sort's stack, and one frame per halving

// Siblings:
//   LastOccurrenceBinaryIterative -- the iterative twin: the same sort,
//     then a loop that narrows to one box, or one that remembers copies.
//   FirstOccurrenceBinaryRecursive -- the mirror: "is this the first k?"
//   FrequencyGivenElementCountOccurrence, NumberRangeRecursive -- call
//     lastOccurrence(a, k), so each pays for the sort.

public final class LastOccurrenceBinaryRecursive {

  public static int lastOccurrence(int[] a, int k) {
    int n = a.length;
    sort(a); // SORT: in place -- the caller's array changes
    return lastOccurrence(a, 0, n - 1, k);
  }

  private static int lastOccurrence(int[] a, int left, int right, int k) {
    if (right < left) { // EMPTY: k is absent
      return -1;
    }

    int mid = left + (right - left) / 2;

    if ((mid == right || k < a[mid + 1]) && a[mid] == k) { // FOUND: a k with nothing equal after it
      return mid;
    } else if (k < a[mid]) {
      return lastOccurrence(a, left, mid - 1, k); // too big: look left
    } else {
      return lastOccurrence(a, mid + 1, right, k); // too small, or not the last k: look right
    }
  }

  public static void main(String[] args) {
    int[] a = { 1, 30, 40, 50, 60, 60, 70, 23, 20 };
    // sorted: { 1, 20, 23, 30, 40, 50, 60, 60, 70 }
    System.out.println(lastOccurrence(a, 60)); // 7

    int[] a1 = { 2, 2, 3, 5, 6 };
    System.out.println(lastOccurrence(a1, 2)); // 1
    System.out.println(lastOccurrence(a1, 4)); // -1
  }
}