package com.svetanis.algorithms.sorting.mergesort.impl;

import static java.lang.System.arraycopy;

import java.util.Arrays;

// Merge sort (the classic algorithm; LeetCode 912, Sort an Array, is the same task)
//
// Input: an int array a. Sorts it in place into non-decreasing order.
//
// The one idea: a range of one number is sorted. A longer range low..high is cut in the middle,
// each half is sorted by the same method, and then the two sorted halves are merged: left walks
// the left half and right the right half, and the smaller front is written next. The merge reads
// from a copy of the range (aux) because it writes over the same slots in a. When the right half
// is used up first, what remains of the left half is copied across; when the left half is used up
// first, the rest of the right half is already in its final slots.
//
// Time: O(n log n) -- log n levels of halving, and the merges on each level touch every number once.
// Space: O(n) -- aux, plus O(log n) for the recursion; the depth is log n, so no input overflows
//   the stack.
//
// Siblings: MergeTwoHalves -- one merge step on an array that is already two sorted runs.

public final class MergeSort {

  public static void sort(int[] a) {
    int n = a.length;
    int[] aux = new int[n]; // AUX: one scratch array for the whole sort
    sort(a, aux, 0, n - 1);
  }

  private static void sort(int[] a, int[] aux, int low, int high) {
    if (low < high) { // BASE: a range of one number (or none) is already sorted
      int mid = low + (high - low) / 2; // SPLIT: halves low..mid and mid + 1..high
      sort(a, aux, low, mid);
      sort(a, aux, mid + 1, high);
      merge(a, aux, low, mid, high);
    }
  }

  private static void merge(int[] a, int[] aux, int low, int mid, int high) {
    arraycopy(a, low, aux, low, high - low + 1); // COPY the range to aux; a is written over below

    int left = low;
    int right = mid + 1;
    int current = low;

    while (left <= mid && right <= high) {
      if (aux[left] <= aux[right]) { // TAKE the smaller front; <= keeps equal values in order
        a[current] = aux[left++];
      } else {
        a[current] = aux[right++];
      }
      current++;
    }

    int remaining = mid - left; // DRAIN: the right half is used up; copy the rest of the left half
    for (int i = 0; i <= remaining; i++) {
      a[current + i] = aux[left + i];
    }
  }

  public static void main(String[] args) {
    int[] a = { 1000, 80, 10, 50, 70, 60, 90, 20, 30, 40, 0, -1000 };
    sort(a);
    System.out.println(Arrays.toString(a)); // [-1000, 0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 1000]

    int[] b = { 3, 1, 3, 2 };
    sort(b);
    System.out.println(Arrays.toString(b)); // [1, 2, 3, 3]
  }
}