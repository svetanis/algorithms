package com.svetanis.algorithms.search.binary.frequency;

// 540. Single Element in a Sorted Array

// You are given a sorted array where every element appears exactly
// twice, except for one element which appears exactly once. Return the
// single element. The solution must run in O(log n) time and O(1) space.
// Takes 1 <= nums.length <= 10^5 and 0 <= nums[i] <= 10^5.

// Before the single, every pair starts at an even index; the single
// takes one slot, so every pair after it starts at an odd one. Give each
// index a partner -- an even index the one after it, an odd index the
// one before it. Before the single every box matches its partner; from
// the single on every box differs. So "differs from its partner" reads
// F F F T T T over the indices, and the first T is the single.
// Two methods, the same loop, with the two spellings of the partner:
// single writes it out, (mid % 2 == 0) ? mid + 1 : mid - 1; single2
// writes mid ^ 1 -- flipping the last binary digit adds 1 to an even
// number and takes 1 from an odd one, so it is the same index.
// mid rounds down, so mid <= right - 1 and its partner is at most
// right: never past the end. The statement promises exactly one single,
// so a T always exists and no check follows the loop. XOR-ing every
// element also finds it, but reads all n: O(n), not O(log n).

// Time: O(log n)
// Space: O(1)

// Siblings:
//   bits.xor.SingleNumber (136) -- the same question unsorted: XOR in
//     O(n), since there is no order to search.
//   FirstAndLastOccurrence34 (34) -- the same first-T loop, with the test
//     a comparison against a target instead of against a partner.

public final class SingleElementInSortedArray {

	public static int single(int[] nums) {
		int left = 0; // the boxes: every index
		int right = nums.length - 1;
		while (left < right) { // SEARCH: the first index that differs from its partner
			int mid = left + (right - left) / 2; // rounds down, so the partner exists
			int partner = (mid % 2 == 0) ? mid + 1 : mid - 1; // PARTNER: even -> +1, odd -> -1
			if (nums[mid] != nums[partner]) { // TEST: T from the single onward
				right = mid; // T: keep mid
			} else {
				left = mid + 1; // F: drop mid
			}
		}
		return nums[left]; // REPORT: the value, not the index; a single always exists
	}

	// -----------------------------------------------------------
	public static int single2(int[] nums) {
		int left = 0; // the boxes: every index
		int right = nums.length - 1;
		while (left < right) { // SEARCH: the first index that differs from its partner
			int mid = left + (right - left) / 2; // rounds down, so the partner exists
			int partner = mid ^ 1; // PARTNER: flip the last bit -- even -> +1, odd -> -1
			if (nums[mid] != nums[partner]) { // TEST: T from the single onward
				right = mid; // T: keep mid
			} else {
				left = mid + 1; // F: drop mid
			}
		}
		return nums[left]; // REPORT: the value, not the index; a single always exists
	}

	public static void main(String[] args) {
		int[] a1 = { 1, 1, 2, 3, 3, 4, 4, 8, 8 };
		System.out.println(single(a1)); // 2
		System.out.println(single2(a1)); // 2

		int[] a2 = { 3, 3, 7, 7, 10, 11, 11 };
		System.out.println(single(a2)); // 10
		System.out.println(single2(a2)); // 10

		int[] a3 = { 1, 1, 2, 2, 9 };
		System.out.println(single(a3)); // 9 -- the last index, never tested
		System.out.println(single2(a3)); // 9
	}
}
