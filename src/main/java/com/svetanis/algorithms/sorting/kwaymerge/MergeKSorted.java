package com.svetanis.algorithms.sorting.kwaymerge;

import static java.util.Arrays.asList;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

// 23. Merge k Sorted Lists
//
// Input: k lists of integers, each sorted ascending; written here as List<List<Integer>> rather
// than linked lists. Returns one sorted list holding every number of every input list. On
// LeetCode: 0 <= k <= 10^4, 0 <= lists[i].length <= 500, -10^4 <= lists[i][j] <= 10^4, and the
// total length is at most 10^4. A list may be empty.
//
// The one idea: one heap entry (a Node) stands for one list that still has numbers: the number it
// offers now, which list it is, and the index of the number after that. The top of the heap is the
// smallest number any list offers now, and since each list is sorted, it is the smallest number
// not yet written out -- so it can be written out at once, and never needs undoing. Then the same
// list puts its next number into the heap. A list that has run out puts nothing back.
//
// Time: O(n log k) -- n numbers in all, each polled once and offered once, O(log k) each, with at
// most k entries in the heap.
// Space: O(k) -- the heap holds one entry per list; the output list is not counted.
//
// Siblings: MergeKSortedPriorityQueue, in the linkedlist.single.sort package of the data-structures
// repo, is the same heap over linked lists. MergeKSortedArrays is the same merge over k arrays of
// one equal length, into an int[].

public final class MergeKSorted {

	public static List<Integer> merge(List<List<Integer>> lists) {
		Queue<Node> pq = init(lists);
		return merge(lists, pq);
	}

	private static Queue<Node> init(List<List<Integer>> lists) {
		Queue<Node> pq = new PriorityQueue<>();
		for (int i = 0; i < lists.size(); i++) {
			// LC 23 permits [[]] -- an empty list contributes no first element
			if (lists.get(i).isEmpty()) {
				continue; // SKIP: nothing to offer
			}
			int val = lists.get(i).get(0);
			pq.offer(new Node(val, i, 1)); // SEED: each list's first number
		}
		return pq;
	}

	private static List<Integer> merge(List<List<Integer>> lists, Queue<Node> pq) {
		// one by one get the min element
		// from min heap and replace it
		// with next element of its array
		List<Integer> list = new ArrayList<>();
		while (!pq.isEmpty()) {
			// get min element and store it in out
			Node node = pq.poll(); // TAKE: the smallest number any list offers
			list.add(node.val); // RECORD

			// find the next element that will
			// replace the current root of heap
			// the next element belongs to the
			// same array as the current root
			int size = lists.get(node.id).size();
			if (node.next < size) {
				int val = lists.get(node.id).get(node.next);
				int next = node.next + 1;
				pq.offer(new Node(val, node.id, next)); // REFILL: the same list's next number
			}
		}
		return list;
	}

	public static void main(String[] args) {
		List<List<Integer>> lists = new ArrayList<>();
		lists.add(asList(2, 6, 12));
		lists.add(asList(1, 9));
		lists.add(asList(23, 34, 90, 2000));
		System.out.println(merge(lists)); // [1, 2, 6, 9, 12, 23, 34, 90, 2000]

		// LeetCode's example 1: [[1,4,5],[1,3,4],[2,6]]
		List<List<Integer>> example = new ArrayList<>();
		example.add(asList(1, 4, 5));
		example.add(asList(1, 3, 4));
		example.add(asList(2, 6));
		System.out.println(merge(example)); // [1, 1, 2, 3, 4, 4, 5, 6]

		// LeetCode's example 3: [[]]
		List<List<Integer>> empty = new ArrayList<>();
		empty.add(new ArrayList<>());
		System.out.println(merge(empty)); // []

		// values more than Integer.MAX_VALUE apart: the comparison must not overflow
		List<List<Integer>> wide = new ArrayList<>();
		wide.add(asList(-2_000_000_000));
		wide.add(asList(2_000_000_000));
		wide.add(asList(0));
		System.out.println(merge(wide)); // [-2000000000, 0, 2000000000]
	}
}