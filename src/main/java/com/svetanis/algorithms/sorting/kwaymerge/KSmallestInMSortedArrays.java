package com.svetanis.algorithms.sorting.kwaymerge;

import static java.util.Arrays.asList;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

// K-th smallest number among m sorted arrays -- not a LeetCode submission (the nearest
// LeetCode problem is 378, Kth Smallest Element in a Sorted Matrix, see KSmallestInMSortedMatrixPQ).
//
// Input: lists, m lists of integers, each sorted ascending, any of them possibly empty; k, with
// 1 <= k <= the total count of numbers. Returns the k-th smallest of all of them, counting
// repeats (the k-th number of the merged sorted list).
//
// The one idea: one heap entry (a Node) stands for one list that still has numbers: the number it
// offers now, which list it is, and the index of the number after that. The top of the heap is the
// smallest number any list offers now, and since each list is sorted, it is the smallest number
// not yet counted. Take the top k times; the last one taken is the answer. Each time, the same
// list offers its next number; a list that has run out offers nothing.
//
// Time: O(m + k log m) -- up to m entries seeded, then k polls and at most k offers, O(log m)
// each on a heap of at most m entries.
// Space: O(m) -- the heap.
//
// Siblings: MergeKSorted merges all the numbers rather than stopping at the k-th.
// KSmallestInMSortedMatrixPQ is this loop on the rows of a matrix, with the first k rows seeded.

public final class KSmallestInMSortedArrays {

	public static int kSmallest(List<List<Integer>> lists, int k) {
		Queue<Node> pq = init(lists);
		return kSmallest(lists, pq, k);
	}

	private static Queue<Node> init(List<List<Integer>> lists) {
		Queue<Node> pq = new PriorityQueue<>();
		for (int i = 0; i < lists.size(); i++) {
			if (lists.get(i).isEmpty()) {
				continue; // SKIP: an empty list offers nothing
			}
			int val = lists.get(i).get(0);
			pq.offer(new Node(val, i, 1)); // SEED: each list's first number
		}
		return pq;
	}

	private static int kSmallest(List<List<Integer>> lists, Queue<Node> pq, int k) {
		// one by one get the min element
		// from min heap and replace it
		// with next element of its array
		int current = 0, count = 0;
		while (!pq.isEmpty() && count < k) {
			// get min element and store it in out
			Node node = pq.poll(); // TAKE: the smallest number not yet counted
			current = node.val;
			count++; // COUNT: the k-th one taken is the answer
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
		return current; // RETURN: the last number taken
	}

	public static void main(String[] args) {
		List<List<Integer>> lists = new ArrayList<>();
		lists.add(asList(2, 6, 8));
		lists.add(asList(3, 6, 7));
		lists.add(asList(1, 3, 4));
		System.out.println(kSmallest(lists, 5)); // 4

		lists.add(new ArrayList<>()); // an empty list among them
		System.out.println(kSmallest(lists, 9)); // 8
	}
}