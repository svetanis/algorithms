package com.svetanis.algorithms.sorting.kwaymerge;

import static java.util.Arrays.asList;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

// 281. Zigzag Iterator
//
// Input: v1 and v2, two lists of integers, either possibly empty. next() returns their numbers
// alternately -- the first of v1, the first of v2, the second of v1, and so on -- and when one
// list is used up it returns the rest of the other. hasNext() tells whether next() has a number
// left. On LeetCode: 0 <= v1.length, v2.length <= 1000, 1 <= v1.length + v2.length <= 2000,
// -2^31 <= v1[i], v2[i] <= 2^31 - 1. The follow-up asks for k lists; this queue handles that by
// seeding it with k entries instead of two.
//
// The one idea: one queue entry stands for one list that still has numbers: the number it offers
// now, which list it is (an index into the lists), and the index of the number after that, as an
// int[] of three. next() takes the entry at the front, and puts the same list's next number at the
// back of the queue. The queue is first-in first-out, so the lists take turns; a list that has run
// out puts nothing back, and the others keep going. hasNext() is whether the queue is empty.
//
// Time: O(1) per next() and per hasNext() -- the queue never holds more than one entry per list.
// Space: O(1) -- two queue entries (O(k) for k lists); the input lists are referenced, not copied.
//
// Siblings: ZigZagIterator is the same queue with Node entries, a copy of the lists and a merge()
// that drains the iterator. RoundRobin is the same rotation over k lists.

public final class ZigZagIteratorSubmit {

	private Queue<int[]> queue;
	private List<List<Integer>> lists;

	public ZigZagIteratorSubmit(List<Integer> list1, List<Integer> list2) {
		this.lists = build(list1, list2);
		this.queue = init(lists);
	}

	private List<List<Integer>> build(List<Integer> list1, List<Integer> list2) {
		List<List<Integer>> lists = new ArrayList<>();
		lists.add(list1);
		lists.add(list2);
		return lists;
	}

	private Queue<int[]> init(List<List<Integer>> lists) {
		Queue<int[]> queue = new ArrayDeque<>();
		for (int i = 0; i < lists.size(); i++) {
			if (lists.get(i).size() > 0) {
				int val = lists.get(i).get(0);
				queue.offer(new int[] { val, i, 1 }); // SEED: { number, list, next index }
			}
		}
		return queue;
	}

	public boolean hasNext() {
		return !queue.isEmpty();
	}

	public int next() {
		int[] node = queue.poll(); // TAKE: the list whose turn it is
		int id = node[1];
		int next = node[2];
		int size = lists.get(id).size();
		if (next < size) {
			int val = lists.get(id).get(next);
			queue.offer(new int[] { val, id, next + 1 }); // REQUEUE: the same list, at the back
		}
		return node[0]; // RETURN
	}

	public static void main(String[] args) {
		List<Integer> list1 = asList(1, 2);
		List<Integer> list2 = asList(3, 4, 5, 6);
		ZigZagIteratorSubmit zzi = new ZigZagIteratorSubmit(list1, list2);
		List<Integer> out = new ArrayList<>();
		while (zzi.hasNext()) {
			out.add(zzi.next());
		}
		System.out.println(out); // [1, 3, 2, 4, 5, 6]

		ZigZagIteratorSubmit one = new ZigZagIteratorSubmit(new ArrayList<>(), asList(1));
		System.out.println(one.next() + " " + one.hasNext()); // 1 false
	}
}