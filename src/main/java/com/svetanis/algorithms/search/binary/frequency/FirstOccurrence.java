package com.svetanis.algorithms.search.binary.frequency;

import static java.util.Arrays.asList;

import java.util.List;

// First Occurrence of a Target (no LeetCode number)

// Given a list of integers sorted in ascending order and a target,
// return the index of the first element equal to target, or -1 when
// target is not in the list.

// The boxes are the indices. The loop keeps left <= right and reads one
// box at a time. Bigger than target: everything from mid on is too big,
// look left. Smaller: everything up to mid is too small, look right.
// Equal: mid is a copy, but maybe not the first, so remember it in
// index and keep looking left. The last copy remembered is the first
// one; when none was ever seen, index is still -1.
// list.get(mid) == target compares values, not objects: target is an
// int, so the Integer from the list is unboxed first.

// Time: O(log n) -- on a list with get(i) in O(1), such as ArrayList;
//   a LinkedList makes each get a walk
// Space: O(1)

// Siblings:
//   FirstOccurrenceBinaryIterative -- the same loop on an int[] that it
//     sorts first; returns an Optional instead of -1.
//   FirstOccurrenceBinaryRecursive -- sorts first too, and asks of mid
//     "is this the first copy?" instead of remembering one.
//   FirstAndLastOccurrence34 (34) -- the same left-leaning loop with no
//     index variable: left itself ends on the first copy.

public final class FirstOccurrence {

	public static int firstOccurrence(List<Integer> list, int target) {
		int left = 0;
		int right = list.size() - 1;
		int index = -1; // no copy seen yet
		while (left <= right) { // SEARCH: the first copy of target
			int mid = left + (right - left) / 2;
			if (list.get(mid) == target) { // FOUND: a copy -- remember it
				index = mid;
				right = mid - 1; // and look left for an earlier one
			} else if (list.get(mid) < target) {
				left = mid + 1; // too small: look right
			} else {
				right = mid - 1; // too big: look left
			}
		}
		return index; // REPORT: the leftmost copy seen, or -1
	}

	public static void main(String[] args) {
		System.out.println(firstOccurrence(asList(1, 3, 3, 3, 3, 6, 10, 10, 10, 100), 3)); // 1
		System.out.println(firstOccurrence(asList(2, 3, 5, 7, 11, 13, 17, 19), 6)); // -1
		System.out.println(firstOccurrence(asList(2, 3, 5, 7, 11), 2)); // 0
	}
}