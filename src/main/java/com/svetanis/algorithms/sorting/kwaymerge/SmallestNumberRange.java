package com.svetanis.algorithms.sorting.kwaymerge;

import static java.lang.Integer.MAX_VALUE;
import static java.lang.Integer.MIN_VALUE;
import static java.lang.Math.max;
import static java.util.Arrays.asList;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

import com.svetanis.algorithms.intervals.Interval;

// 632. Smallest Range Covering Elements from K Lists
//
// Input: lists, k lists of integers, each sorted ascending and none empty. Returns the smallest
// range [a, b] that holds at least one number from every list; a range is smaller when it is
// narrower, and between equal widths when its start is smaller. On LeetCode: 1 <= k <= 3500,
// 1 <= lists[i].length <= 50, -10^5 <= lists[i][j] <= 10^5.
//
// The one idea: one heap entry (a Node) stands for one list: the number it offers now, which list
// it is, and the index of the number after that. While the heap holds one entry from every list,
// those k numbers form a range that covers every list: its start is the heap's top (the smallest)
// and its end is the largest number among them, kept in max. Record it if it is narrower than the
// best so far. Then the top is the only number that can be dropped to try for a narrower range --
// a range starting at it can only get wider by waiting -- so remove it and let its own list offer
// the next number, raising max if that number is larger. The loop stops when a list has run out,
// since no range can cover it any more.
//
// Time: O(n log k) -- n numbers in all, each polled and offered once on a heap of at most k
// entries.
// Space: O(k) -- the heap.
//
// Siblings: search.heap.MinRangeKWayMerge and search.heap.MinRangeSlidingWindow solve the same
// problem.

public final class SmallestNumberRange {

	public static Interval smallestRange(List<List<Integer>> lists) {
		Queue<Node> pq = init(lists);
		return smallestRange(lists, pq, largestFirst(lists));
	}

	private static Queue<Node> init(List<List<Integer>> lists) {
		Queue<Node> pq = new PriorityQueue<>();
		for (int i = 0; i < lists.size(); i++) {
			int val = lists.get(i).get(0);
			pq.offer(new Node(val, i, 1)); // SEED: each list's first number
		}
		return pq;
	}

	private static int largestFirst(List<List<Integer>> lists) {
		int max = MIN_VALUE;
		for (List<Integer> list : lists) {
			max = max(max, list.get(0)); // MAX: the largest of the numbers seeded
		}
		return max;
	}

	private static Interval smallestRange(List<List<Integer>> lists, Queue<Node> pq, int max) {
		// one by one get the min element
		// from min heap and replace it
		// with next element of its array
		int start = 0, end = MAX_VALUE;
		long best = Long.MAX_VALUE; // a width can pass Integer.MAX_VALUE
		while (pq.size() == lists.size()) { // WALK: while every list is still covered
			Node node = pq.poll(); // TAKE: the start of the current range
			int curr = node.val;
			long width = (long) max - curr; // widened before the subtraction
			if (width < best) { // RECORD: strictly narrower only, so the smaller start wins a tie
				best = width;
				start = curr;
				end = max;
			}
			// find the next element that will
			// replace the current root of heap
			// the next element belongs to the
			// same array as the current root
			int size = lists.get(node.id).size();
			if (node.next < size) {
				int val = lists.get(node.id).get(node.next);
				max = max(max, val); // MAX: the new number may be the new end
				int next = node.next + 1;
				pq.offer(new Node(val, node.id, next)); // REFILL: the same list's next number
			}
		}
		return new Interval(start, end); // RETURN: the narrowest range recorded
	}

	public static void main(String[] args) {
		List<List<Integer>> lists = new ArrayList<>();
		lists.add(asList(1, 5, 8));
		lists.add(asList(4, 12));
		lists.add(asList(7, 8, 10));
		System.out.println(smallestRange(lists)); // [4, 7]

		// LeetCode's example 1: [[4,10,15,24,26],[0,9,12,20],[5,18,22,30]]
		List<List<Integer>> example = new ArrayList<>();
		example.add(asList(4, 10, 15, 24, 26));
		example.add(asList(0, 9, 12, 20));
		example.add(asList(5, 18, 22, 30));
		System.out.println(smallestRange(example)); // [20, 24]

		// values far apart: the widths pass Integer.MAX_VALUE
		List<List<Integer>> wide = new ArrayList<>();
		wide.add(asList(-2_000_000_000, 0));
		wide.add(asList(2_000_000_000));
		System.out.println(smallestRange(wide)); // [0, 2000000000]
	}
}