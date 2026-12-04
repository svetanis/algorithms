package com.svetanis.algorithms.sorting.kwaymerge;

import static java.util.Arrays.asList;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Queue;

// Smallest number common to k sorted arrays -- not a LeetCode submission (LeetCode 1198, Find
// Smallest Common Element in All Rows, is the same question on the rows of a matrix).
//
// Input: lists, k lists of integers, each sorted ascending, any length, repeats allowed. Returns
// the smallest number that appears in every list, or an empty Optional when there is none.
//
// The one idea: one heap entry (a Node) stands for one list that still has numbers: the number it
// offers now, which list it is, and the index of the number after that. The heap's top is the
// smallest number offered. If the heap holds one entry from every list and all of them offer the
// same number, that number is in every list; and since nothing smaller is left in any list, it is
// the smallest common one -- return it. Otherwise the smallest offered number is missing from some
// list (that list offers something larger, or has run out), so it cannot be common: its list moves
// on alone. When the heap runs empty, no number was common.
//
// Time: O(n * k) -- n numbers in all, each polled once, and each step checks the k heap entries
// for a common value.
// Space: O(k) -- the heap.
//
// Siblings: iterator.SmallestCommonElementKSortedArrays is the same algorithm over iterators.
// IntersectionKSortedArrays keeps going and returns every common number.

public final class SmallestCommonElementKSortedArrays {

	public static Optional<Integer> smallestCommon(List<List<Integer>> lists) {
		Queue<Node> queue = init(lists);
		while (!queue.isEmpty()) {
			if (isUnival(queue, lists.size())) { // COMMON: every list offers the same number
				return Optional.of(queue.peek().val); // RETURN: nothing smaller is left anywhere
			}
			nextSmallest(queue, lists); // SKIP: the smallest offered number is not common
		}
		return Optional.empty();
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

	private static Queue<Node> init(List<List<Integer>> lists) {
		Queue<Node> queue = new PriorityQueue<>();
		for (int i = 0; i < lists.size(); i++) {
			if (lists.get(i).size() > 0) {
				int val = lists.get(i).get(0);
				queue.offer(new Node(val, i, 1)); // SEED: each list's first number
			}
		}
		return queue;
	}

	private static void nextSmallest(Queue<Node> queue, List<List<Integer>> lists) {
		Node node = queue.poll();
		int id = node.id;
		int next = node.next;
		int size = lists.get(id).size();
		if (next < size) {
			int val = lists.get(id).get(next);
			queue.offer(new Node(val, id, next + 1)); // REFILL: the same list's next number
		}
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
