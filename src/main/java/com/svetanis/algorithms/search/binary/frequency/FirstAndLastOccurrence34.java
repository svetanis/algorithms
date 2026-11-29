package com.svetanis.algorithms.search.binary.frequency;

import java.util.Arrays;

// 34. Find First and Last Position of Element in Sorted Array

// Given an array of integers sorted in non-decreasing order and a
// target, return the first and the last index holding target as a pair
// [first, last], or [-1, -1] when target is absent. The solution must
// run in O(log n) time. Takes 0 <= nums.length <= 10^5, and values and
// target in -10^9 .. 10^9.

// The boxes are the indices. "a[mid] >= target" reads F F F T T T over
// them, and it flips only once because the array is sorted. The first
// T is the number of elements below target -- where the first copy
// would sit. firstOccurrence finds it with a left <= right loop: a mid
// smaller than target is dropped to the left of the range, and a mid
// that is equal or bigger is dropped to the right, so left ends on the
// first T. Asked again for target + 1, the same search lands one past
// the last copy. When the two answers are equal, no copy lies between
// them: target is absent.

// Time: O(log n) -- two binary searches
// Space: O(1)

// Siblings:
//   NumberRangeIterative -- the same pair, with one search that keeps
//     the last index it saw equal, run once leaning left and once right.
//   NumberRangeRecursive -- the same pair from the two recursive
//     first / last searches.
//   FrequencyGivenElementCountOccurrence -- last - first + 1: how many.
//   SingleElementInSortedArray (540) -- a first-T loop whose test reads
//     a partner box instead of a target.

public final class FirstAndLastOccurrence34 {

	public static int[] firstAndLast(int[] a, int target) {
		// long: target + 1 is the whole trick, and it wraps to
		// MIN_VALUE when target is Integer.MAX_VALUE
		int left = firstOccurrence(a, target); // SEARCH: the first copy, or where it would sit
		int right = firstOccurrence(a, target + 1L); // SEARCH: one past the last copy
		if (left == right) { // TEST: nothing between the two -- target is absent
			return new int[] { -1, -1 };
		}
		return new int[] { left, right - 1 }; // REPORT: the last copy is one before right
	}

	// returns how many elements are strictly below target, which is
	// also the index the first one would sit at
	private static int firstOccurrence(int[] a, long target) {
		int left = 0;
		int right = a.length - 1;
		while (left <= right) { // SEARCH: the first index with a[i] >= target
			int mid = left + (right - left) / 2;
			if (target < a[mid]) {
				right = mid - 1; // too big: look left
			} else if (target > a[mid]) {
				left = mid + 1; // too small: look right
			} else { // a[mid] == target
				right = mid - 1; // equal: look left for an earlier copy
			}
		}
		return left; // REPORT: the first index not below target
	}

	public static void main(String[] args) {
		int[] a = { 5, 7, 7, 8, 8, 10 };
		System.out.println(Arrays.toString(firstAndLast(a, 8))); // [3, 4]
		System.out.println(Arrays.toString(firstAndLast(a, 6))); // [-1, -1]
	}
}