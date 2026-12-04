package com.svetanis.algorithms.sorting.kwaymerge.iterator;

import static com.svetanis.algorithms.sorting.kwaymerge.iterator.IntersectionKSortedArrays.isUnival;
import static java.util.Arrays.asList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Queue;

// Smallest number common to k sorted arrays, over iterators -- not a LeetCode submission (LeetCode
// 1198, Find Smallest Common Element in All Rows, is the same question on the rows of a matrix).
//
// Input: lists, k lists of integers, each sorted ascending, any length, repeats allowed. Returns
// the smallest number that appears in every list, or an empty Optional when there is none.
//
// The one idea: one heap entry (an Entry) stands for one list that still has numbers: the number
// it offers now and the rest of the list as an iterator. The heap's top is the smallest number
// offered. If the heap holds one entry from every list and all of them offer the same number, that
// number is in every list; and since nothing smaller is left in any list, it is the smallest
// common one -- return it. Otherwise the smallest offered number is missing from some list (that
// list offers something larger, or has run out), so it cannot be common: its list moves on alone.
// When the heap runs empty, no number was common.
//
// Time: O(n * k) -- n numbers in all, each polled once, and each step checks the k heap entries
// for a common value.
// Space: O(k) -- the heap.
//
// Siblings: kwaymerge.SmallestCommonElementKSortedArrays is the same algorithm with Node and list
// indexes. IntersectionKSortedArrays in this package keeps going and returns every common number;
// its isUnival is used here.

public final class SmallestCommonElementKSortedArrays {

	public static Optional<Integer> smallestCommon(List<List<Integer>> lists) {
		int n = lists.size();
		Queue<Entry<Integer>> queue = init(lists);
		while (!queue.isEmpty()) {
			if (isUnival(queue, n)) { // COMMON: every list offers the same number
				return Optional.of(queue.peek().getValue()); // RETURN: nothing smaller is left anywhere
			}
			nextSmallest(queue); // SKIP: the smallest offered number is not common
		}
		return Optional.empty();
	}

	private static <C extends Comparable<C>> Queue<Entry<C>> init(List<List<C>> lists) {
		Queue<Entry<C>> queue = new PriorityQueue<>();
		for (List<C> list : lists) {
			Iterator<C> iter = list.iterator();
			if (iter.hasNext()) {
				queue.offer(new Entry<>(iter.next(), iter)); // SEED: each list's first number
			}
		}
		return queue;
	}

	private static <C extends Comparable<C>> C nextSmallest(Queue<Entry<C>> queue) {
		Entry<C> entry = queue.poll();
		C value = entry.getValue();
		if (entry.readNext()) {
			queue.offer(entry); // REFILL: the same list, with its following number
		}
		return value;
	}

	public static void main(String[] args) {
		List<List<Integer>> lists = build();
		System.out.println(smallestCommon(lists)); // Optional[10]
		List<List<Integer>> lists2 = build2();
		System.out.println(smallestCommon(lists2)); // Optional[1]
		List<List<Integer>> lists3 = new ArrayList<>();
		lists3.add(asList(1, 2));
		lists3.add(asList(3, 4));
		System.out.println(smallestCommon(lists3)); // Optional.empty
	}

	private static List<List<Integer>> build() {
		List<List<Integer>> lists = new ArrayList<>();
		lists.add(asList(1, 3, 5, 10, 20));
		lists.add(asList(2, 4, 5, 10, 10, 20));
		lists.add(asList(2, 4, 10, 20));
		return lists;
	}

	private static List<List<Integer>> build2() {
		List<List<Integer>> lists = new ArrayList<>();
		lists.add(asList(1, 3, 5, 7));
		lists.add(asList(1, 1, 3, 5, 7));
		lists.add(asList(1, 4, 7, 9));
		lists.add(asList(1, 7));
		lists.add(asList(1, 2, 3, 7));
		return lists;
	}
}
