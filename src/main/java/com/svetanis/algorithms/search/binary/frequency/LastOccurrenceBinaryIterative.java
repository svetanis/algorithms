package com.svetanis.algorithms.search.binary.frequency;

import static java.util.Arrays.sort;

// Last Occurrence after Sorting, iterative (no LeetCode number)

// Given an array of integers in any order and a target, sort the array
// and return the index of the last target in the sorted order, or -1
// when target is absent. As the code assumes: the sort happens in
// place, so the caller's array comes back sorted.

// Two loops over the indices of the sorted array.
// lastOccurrence2 keeps left <= right and reads one box at a time:
// bigger than target, look left; smaller, look right; equal, remember
// mid in index and keep looking right for a later copy. The last copy
// remembered is the last one; if none was seen, index is still -1.
// lastOccurrence narrows to one box instead. "a[i] <= target" reads
// T T T F F F, and the last copy, if there is one, is the last T. An
// equal mid is kept (left = mid), so mid must round up: with the lower
// mid, a range of two would set left = mid = left and never shrink.
// The loop ends on one box it never compared with target, so the return
// checks it -- and checks right >= 0, because an empty array leaves
// right at -1.

// Time: O(n log n) -- the sort; each search after it is O(log n)
// Space: O(log n) -- the sort's stack; the searches are O(1)

// Siblings:
//   LastOccurrenceBinaryRecursive -- the recursive twin: sorts the same
//     way, then asks of mid "is this the last copy?"
//   FirstOccurrenceBinaryIterative -- the mirror: on equal it remembers
//     and looks left.
//   NumberRangeIterative -- lastOccurrence2's loop and its mirror in one
//     method, chosen by a flag, on an array already sorted.

public final class LastOccurrenceBinaryIterative {

	public static int lastOccurrence2(int[] a, int target) {
		sort(a); // SORT: in place -- the caller's array changes
		int left = 0;
		int right = a.length - 1;
		int index = -1; // no copy seen yet
		while (left <= right) { // SEARCH: the last copy of target
			int mid = left + (right - left) / 2;
			if (target < a[mid]) {
				right = mid - 1; // too big: look left
			} else if (target > a[mid]) {
				left = mid + 1; // too small: look right
			} else { // FOUND: a[mid] == target -- remember it
				index = mid;
				left = mid + 1; // and look right for a later one
			}
		}
		return index; // REPORT: the rightmost copy seen, or -1
	}

	public static int lastOccurrence(int[] a, int target) {
		sort(a); // SORT: in place -- the caller's array changes
		int left = 0;
		int right = a.length - 1;
		while (left < right) { // SEARCH: narrow to one box
			int mid = left + (right - left + 1) / 2; // rounds up: left = mid must move left
			if (target < a[mid]) {
				right = mid - 1; // too big: look left
			} else if (target > a[mid]) {
				left = mid + 1; // too small: look right
			} else {
				left = mid; // equal: keep mid, a later copy may follow
			}
		}
		return right >= 0 && a[right] == target ? right : -1; // REPORT: the one box left, if it is target
	}

	public static void main(String[] args) {

		int[] a = { 1, 30, 40, 50, 60, 60, 70, 23, 20 };
		// sorted: { 1, 20, 23, 30, 40, 50, 60, 60, 70 }
		System.out.println(lastOccurrence(a, 60)); // 7

		int[] a1 = { 2, 2, 3, 5, 6 };
		System.out.println(lastOccurrence(a1, 2)); // 1

		int[] a2 = { 1, 3, 5, 5, 5, 5, 67, 123, 125 };
		System.out.println(lastOccurrence(a2, 5)); // 5

		int[] a3 = { 1, 3, 5, 5, 5, 5, 7, 123, 125 };
		System.out.println(lastOccurrence(a3, 7)); // 6

		int[] a4 = { 5, 7, 7, 8, 8, 10 };
		System.out.println(lastOccurrence(a4, 6)); // -1

		int[] a5 = {};
		System.out.println(lastOccurrence(a5, 6)); // -1 -- an empty array
		System.out.println(lastOccurrence2(a5, 6)); // -1
	}
}