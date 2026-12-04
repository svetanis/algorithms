package com.svetanis.algorithms.sorting.kwaymerge;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

// Round robin over k lists -- not a LeetCode submission (LeetCode 281, Zigzag Iterator, is the
// k = 2 case, and its follow-up asks for k lists; see ZigZagIteratorSubmit).
//
// Input: lists, k lists of integers, any lengths, any of them possibly empty. They need not be
// sorted. Returns one list: the first number of each list in turn, then the second number of each
// list that has one, and so on, until every list is used up.
//
// The one idea: one queue entry (a Node) stands for one list that still has numbers: the number it
// offers now, which list it is, and the index of the number after that. Take the entry at the
// front, write its number out, and put the same list's next number at the back of the queue. The
// queue is first-in first-out, so every list gets one turn before any list gets a second one. A
// list that has run out puts nothing back, and drops out of the rotation.
//
// Time: O(n + k) -- k entries seeded, then n numbers in all, each polled and offered once in O(1).
// Space: O(k) -- the queue holds one entry per list; the output list is not counted.
//
// Siblings: iterator.RoundRobin is the same rotation over iterators. ZigZagIterator is it for two
// lists, behind hasNext and next.

public final class RoundRobin {

	public static List<Integer> roundRobin(List<List<Integer>> lists) {
		Queue<Node> queue = init(lists);
		return merge(queue, lists);
	}

	private static Queue<Node> init(List<List<Integer>> lists) {
		Queue<Node> queue = new ArrayDeque<>();
		for (int i = 0; i < lists.size(); i++) {
			if (lists.get(i).size() > 0) {
				int val = lists.get(i).get(0);
				queue.offer(new Node(val, i, 1)); // SEED: each list's first number, in list order
			}
		}
		return queue;
	}

	private static List<Integer> merge(Queue<Node> queue, List<List<Integer>> lists) {
		List<Integer> list = new ArrayList<>();
		while (!queue.isEmpty()) {
			Node node = queue.poll(); // TAKE: the list whose turn it is
			int id = node.id;
			int next = node.next;
			int size = lists.get(id).size();
			if (next < size) {
				int val = lists.get(id).get(next);
				queue.offer(new Node(val, id, next + 1)); // REQUEUE: the same list, at the back
			}
			list.add(node.val); // RECORD
		}
		return list;
	}

	public static void main(String[] args) {
		List<List<Integer>> lists = build();
		System.out.println(roundRobin(lists)); // [1, 2, 0, 6, 3, 4, 1, 7, 5, 6, 2, 8, 7, 8, 3, 9, 10, 4, 5]
	}

	private static List<List<Integer>> build() {
		List<List<Integer>> lists = new ArrayList<>();
		lists.add(new ArrayList<>(List.of(1, 3, 5, 7, 9)));
		lists.add(new ArrayList<>(List.of(2, 4, 6, 8, 10)));
		lists.add(new ArrayList<>());
		lists.add(new ArrayList<>(List.of(0, 1, 2, 3, 4, 5)));
		lists.add(new ArrayList<>(List.of(6, 7, 8)));
		return lists;
	}
}
