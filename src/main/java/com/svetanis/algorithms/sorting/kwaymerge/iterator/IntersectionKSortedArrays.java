package com.svetanis.algorithms.sorting.kwaymerge.iterator;

import static java.util.Arrays.asList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

// Common numbers of k sorted arrays, over iterators -- not a LeetCode submission (LeetCode 1213,
// Intersection of Three Sorted Arrays, is the k = 3 case with strictly increasing arrays).
//
// Input: lists, k lists of integers, each sorted ascending, any length, repeats allowed. Returns
// the numbers that appear in every list, ascending; a number repeated in the lists comes out as
// many times as it appears in the list that has it the fewest times (10 twice in one list and
// once in another comes out once).
//
// The one idea: one heap entry (an Entry) stands for one list that still has numbers: the number
// it offers now and the rest of the list as an iterator. The heap's top is the smallest number
// offered. If the heap holds one entry from every list and all of them offer the same number, that
// number is in every list: record it and move every list on by one. Otherwise the smallest
// offered number is missing from some list -- that list offers something larger, or has run out --
// so it cannot be common, and its list moves on alone. When a list has run out, the heap can never
// hold k entries again and the rest is only drained.
//
// Time: O(n * k) -- n numbers in all, each polled once, and each step checks the k heap entries
// for a common value.
// Space: O(k) -- the heap; the output list is not counted.
//
// Siblings: kwaymerge.IntersectionKSortedArrays is the same algorithm with Node and list indexes.
// SmallestCommonElementKSortedArrays in this package stops at the first common number and uses
// this class's isUnival.

public final class IntersectionKSortedArrays {

	public static List<Integer> intersection(List<List<Integer>> lists) {
		int n = lists.size();
		Queue<Entry<Integer>> queue = init(lists);
		List<Integer> list = new ArrayList<>();
		while (!queue.isEmpty()) {
			if (isUnival(queue, n)) { // COMMON: every list offers the same number
				list.add(queue.peek().getValue()); // RECORD
				readNext(queue);
			} else {
				nextSmallest(queue); // SKIP: the smallest offered number is not common
			}
		}
		return list;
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

	public static <C extends Comparable<C>> boolean isUnival(Queue<Entry<C>> queue, int n) {
		if (queue.size() != n || queue.isEmpty()) {
			return false; // a list has run out, or there are no lists
		}
		C first = queue.peek().getValue();
		for (Entry<C> entry : queue) {
			if (entry.getValue().compareTo(first) != 0) {
				return false; // CHECK: two lists offer different numbers
			}
		}
		return true;
	}

	private static <C extends Comparable<C>> void readNext(Queue<Entry<C>> queue) {
		List<Entry<C>> heads = new ArrayList<>(queue); // TAKE: every list's current head, all at once
		queue.clear();
		for (Entry<C> head : heads) {
			if (head.readNext()) { // each list moves on exactly once
				queue.offer(head); // REFILL
			}
		}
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
		System.out.println(intersection(lists)); // [10, 20]
		List<List<Integer>> lists2 = build2();
		System.out.println(intersection(lists2)); // [1, 7]
		List<List<Integer>> lists3 = new ArrayList<>();
		lists3.add(asList(5, 5));
		lists3.add(asList(5, 5));
		lists3.add(asList(5, 5));
		System.out.println(intersection(lists3)); // [5, 5]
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
