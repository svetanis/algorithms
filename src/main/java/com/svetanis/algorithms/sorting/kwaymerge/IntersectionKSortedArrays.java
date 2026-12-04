package com.svetanis.algorithms.sorting.kwaymerge;

import static java.util.Arrays.asList;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

// Common numbers of k sorted arrays -- not a LeetCode submission (LeetCode 1213, Intersection of
// Three Sorted Arrays, is the k = 3 case with strictly increasing arrays).
//
// Input: lists, k lists of integers, each sorted ascending, any length, repeats allowed. Returns
// the numbers that appear in every list, ascending; a number repeated in the lists comes out as
// many times as it appears in the list that has it the fewest times (10 twice in one list and
// once in another comes out once).
//
// The one idea: one heap entry (a Node) stands for one list that still has numbers: the number it
// offers now, which list it is, and the index of the number after that. The heap's top is the
// smallest number offered. If the heap holds one entry from every list and all of them offer the
// same number, that number is in every list: record it and move every list on by one. Otherwise
// the smallest offered number is missing from some list -- that list offers something larger, or
// has run out -- so it cannot be common, and its list moves on alone. When a list has run out, the
// heap can never hold k entries again and the rest is only drained.
//
// Time: O(n * k) -- n numbers in all, each polled once, and each step checks the k heap entries
// for a common value.
// Space: O(k) -- the heap; the output list is not counted.
//
// Siblings: iterator.IntersectionKSortedArrays is the same algorithm over iterators.
// SmallestCommonElementKSortedArrays stops at the first common number.

public final class IntersectionKSortedArrays {

	public static List<Integer> intersection(List<List<Integer>> lists) {
		int n = lists.size();
		Queue<Node> queue = init(lists);
		List<Integer> list = new ArrayList<>();
		while (!queue.isEmpty()) {
			if (isUnival(queue, n)) { // COMMON: every list offers the same number
				list.add(queue.peek().val); // RECORD
				readNext(queue, lists);
			} else {
				nextSmallest(queue, lists); // SKIP: the smallest offered number is not common
			}
		}
		return list;
	}

	private static void readNext(Queue<Node> queue, List<List<Integer>> lists) {
		List<Node> heads = new ArrayList<>(queue); // TAKE: every list's current head, all at once
		queue.clear();
		for (Node head : heads) {
			advance(head, queue, lists); // each list moves on exactly once
		}
	}

	private static void nextSmallest(Queue<Node> queue, List<List<Integer>> lists) {
		advance(queue.poll(), queue, lists);
	}

	private static void advance(Node node, Queue<Node> queue, List<List<Integer>> lists) {
		int id = node.id;
		int size = lists.get(id).size();
		int next = node.next;
		if (next < size) {
			int value = lists.get(id).get(next);
			queue.offer(new Node(value, id, next + 1)); // REFILL: the same list's next number
		}
	}

	private static Queue<Node> init(List<List<Integer>> lists) {
		Queue<Node> queue = new PriorityQueue<>();
		for (int i = 0; i < lists.size(); i++) {
			int size = lists.get(i).size();
			if (size > 0) {
				int val = lists.get(i).get(0);
				queue.offer(new Node(val, i, 1)); // SEED: each list's first number
			}
		}
		return queue;
	}

	public static boolean isUnival(Queue<Node> queue, int size) {
		if (queue.size() != size || queue.isEmpty()) {
			return false; // a list has run out, or there are no lists
		}
		int first = queue.peek().val;
		for (Node node : queue) {
			if (node.val != first) {
				return false; // CHECK: two lists offer different numbers
			}
		}
		return true;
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
