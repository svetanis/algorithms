package com.svetanis.algorithms.search.binary.frequency;

import static java.util.Arrays.sort;

// First Occurrence after Sorting, recursive (no LeetCode number)

// Given an array of integers in any order and a value k, sort the array
// and return the index of the first k in the sorted order, or -1 when k
// is absent. As the code assumes: the sort happens in place, so the
// caller's array comes back sorted. The four-argument overload skips
// the sort and searches a[left .. right] of an array already sorted.

// The boxes are the indices of the sorted array. Instead of remembering
// copies, each call asks of mid: "is this the first k?" It is when
// a[mid] == k and either mid is index 0 or the box before it is
// smaller than k. If not, a mid smaller than k sends the search right;
// anything else -- bigger than k, or a k with another k before it --
// sends it left, where the first k must be. An empty range means k is
// absent.

// Time: O(n log n) through firstOccurrence(a, k) -- the sort; the
//   search alone, the four-argument overload, is O(log n)
// Space: O(log n) -- the sort's stack, and one frame per halving

// Siblings:
//   FirstOccurrenceBinaryIterative -- the iterative twin: the same sort,
//     then a loop that remembers each copy it sees and looks left.
//   LastOccurrenceBinaryRecursive -- the mirror: "is this the last k?"
//   IsMajoritySortedRecursive, FrequencyGivenElementCountOccurrence,
//     NumberRangeRecursive -- each calls firstOccurrence(a, k), so each
//     pays for the sort.
//   search.binary.matrix.RowWithMaxOnesBinary, RowWithMaxOnesStaircase -- call the
//     four-argument overload with k = 1 on each sorted row: no sort.

public final class FirstOccurrenceBinaryRecursive {

  public static int firstOccurrence(int[] a, int k) {
    int n = a.length;
    sort(a); // SORT: in place -- the caller's array changes
    return firstOccurrence(a, 0, n - 1, k);
  }

  public static int firstOccurrence(int[] a, int left, int right, int k) {
    if (right < left) { // EMPTY: k is absent
      return -1;
    }
    int mid = left + (right - left) / 2;
    if ((mid == 0 || k > a[mid - 1]) && a[mid] == k) { // FOUND: a k with nothing equal before it
      return mid;
    } else if (k > a[mid]) {
      return firstOccurrence(a, mid + 1, right, k); // too small: look right
    } else {
      return firstOccurrence(a, left, mid - 1, k); // too big, or not the first k: look left
    }
  }

  public static void main(String[] args) {
    int[] a = { 1, 30, 40, 50, 60, 70, 23, 20 };
    // sorted: { 1, 20, 23, 30, 40, 50, 60, 70 }
    System.out.println(firstOccurrence(a, 60)); // 6

    int[] a1 = { 5, 1, 5, 5 };
    System.out.println(firstOccurrence(a1, 5)); // 1 -- sorted: { 1, 5, 5, 5 }
    System.out.println(firstOccurrence(a1, 4)); // -1
  }
}