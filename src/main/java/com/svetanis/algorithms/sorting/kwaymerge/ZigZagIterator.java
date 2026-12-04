package com.svetanis.algorithms.sorting.kwaymerge;

import static java.util.Arrays.asList;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

// Zigzag iterator over two lists -- not the LeetCode submission (that is ZigZagIteratorSubmit, for
// 281. Zigzag Iterator); this one reuses Node and adds merge(), which drains the iterator.
//
// Input: list1 and list2, two lists of integers, either possibly empty. next() returns their
// numbers alternately -- the first of list1, the first of list2, the second of list1, and so on --
// and when one list is used up it returns the rest of the other. hasNext() tells whether next()
// has a number left. The constructor copies the two lists. Calling next() when hasNext() is false
// is not allowed. On LeetCode: 0 <= v1.length, v2.length <= 1000, 1 <= v1.length + v2.length <=
// 2000, -2^31 <= v1[i], v2[i] <= 2^31 - 1.
//
// The one idea: one queue entry (a Node) stands for one list that still has numbers: the number it
// offers now, which list it is, and the index of the number after that. next() takes the entry at
// the front, and puts the same list's next number at the back of the queue. The queue is first-in
// first-out, so the two lists take turns; a list that has run out puts nothing back, and the other
// one simply keeps going. hasNext() is whether the queue is empty.
//
// Time: O(1) per next() and per hasNext() -- the queue never holds more than two entries.
// Space: O(n1 + n2) -- the copies of the two lists; the queue holds at most two entries.
//
// Siblings: ZigZagIteratorSubmit is the submission, with an int[] in place of Node and no copy.
// RoundRobin is the same rotation over k lists.

public final class ZigZagIterator {

	private Queue<Node> queue;
	private List<List<Integer>> lists;

	public ZigZagIterator(List<Integer> list1, List<Integer> list2) {
		this.lists = build(list1, list2);
		this.queue = init(lists);

	}

	private List<List<Integer>> build(List<Integer> list1, List<Integer> list2) {
		List<List<Integer>> lists = new ArrayList<>();
		lists.add(new ArrayList<>(list1));
		lists.add(new ArrayList<>(list2));
		return lists;
	}

	private Queue<Node> init(List<List<Integer>> lists) {
		Queue<Node> queue = new ArrayDeque<>();
		for (int i = 0; i < lists.size(); i++) {
			if (lists.get(i).size() > 0) {
				int val = lists.get(i).get(0);
				queue.offer(new Node(val, i, 1)); // SEED: each non-empty list, list1 first
			}
		}
		return queue;
	}

	public List<Integer> merge() {
		List<Integer> list = new ArrayList<>();
		while (hasNext()) {
			list.add(next()); // DRAIN: every number, in zigzag order
		}
		return list;
	}

	public boolean hasNext() {
		return !queue.isEmpty();
	}

	public int next() {
		Node node = queue.poll(); // TAKE: the list whose turn it is
		int id = node.id;
		int next = node.next;
		int size = lists.get(id).size();
		if (next < size) {
			int val = lists.get(id).get(next);
			queue.offer(new Node(val, id, next + 1)); // REQUEUE: the same list, at the back
		}
		return node.val; // RETURN
	}

	public static void main(String[] args) {
		List<Integer> list1 = asList(1, 2);
		List<Integer> list2 = asList(3, 4, 5, 6);
		ZigZagIterator zzi = new ZigZagIterator(list1, list2);
		System.out.println(zzi.merge()); // [1, 3, 2, 4, 5, 6]

		ZigZagIterator empty = new ZigZagIterator(asList(1), new ArrayList<>());
		System.out.println(empty.next() + " " + empty.hasNext()); // 1 false
	}
}