package com.svetanis.algorithms.sorting.kwaymerge.iterator;

import static com.svetanis.algorithms.sorting.kwaymerge.iterator.KwayMerge.merge;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

// Round robin over k lists of any Comparable type -- not a LeetCode submission (LeetCode 281,
// Zigzag Iterator, is the k = 2 case; see kwaymerge.ZigZagIteratorSubmit).
//
// Input: lists, k lists of values, any lengths, any of them possibly empty. They need not be
// sorted. Returns one list: the first value of each list in turn, then the second value of each
// list that has one, and so on, until every list is used up.
//
// The one idea: one queue entry (an Entry) stands for one list that still has values: the value it
// offers now and the rest of the list as an iterator. The queue is first-in first-out, so taking
// the front entry, writing its value out and putting the same list back at the end gives every
// list one turn before any list gets a second one. KwayMerge.merge(queue) does exactly that; only
// the queue is different -- a plain queue in list order here, a heap by value there. A list that
// has run out is not put back, and drops out of the rotation.
//
// Time: O(n + k) -- k entries seeded, then n values in all, each polled and offered once in O(1).
// Space: O(k) -- the queue holds one entry per list; the output list is not counted.
//
// Siblings: kwaymerge.RoundRobin is the same rotation with Node and list indexes.
// KwayMerge in this package is the merge by value that shares merge(queue).

public final class RoundRobin {

	public static <C extends Comparable<C>> List<C> roundRobin(List<List<C>> lists) {
		Queue<Entry<C>> queue = init(lists);
		return merge(queue);
	}

	private static <C extends Comparable<C>> Queue<Entry<C>> init(List<List<C>> lists) {
		Queue<Entry<C>> queue = new ArrayDeque<>();
		for (List<C> list : lists) {
			Iterator<C> iter = list.iterator();
			if (iter.hasNext()) {
				queue.offer(new Entry<>(iter.next(), iter)); // SEED: each list's first value, in list order
			}
		}
		return queue;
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

	public static void main(String[] args) {
		List<List<Integer>> lists = build();
		System.out.println(roundRobin(lists)); // [1, 2, 0, 6, 3, 4, 1, 7, 5, 6, 2, 8, 7, 8, 3, 9, 10, 4, 5]
	}
}
