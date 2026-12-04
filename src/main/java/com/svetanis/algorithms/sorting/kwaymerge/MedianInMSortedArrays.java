package com.svetanis.algorithms.sorting.kwaymerge;

import static java.util.Arrays.asList;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

import com.svetanis.algorithms.search.median.OnlineMedianTwoHeapsRemove;

// Median of m sorted arrays -- not a LeetCode submission (LeetCode 4, Median of Two Sorted
// Arrays, is the two-array case; see search.median.MedianTwoSortedArraysPartition).
//
// Input: lists, m lists of integers, each sorted ascending, any of them possibly empty; at least
// one number in all. Returns the median of all the numbers together as an int: the middle number
// when the count is odd, and when it is even the average of the two middle numbers, with the
// fraction cut off toward zero (3 and 4 give 3).
//
// The one idea: a heap with one entry per list (a Node: the number the list offers now, which
// list it is, the index after that) gives the numbers of all the lists in ascending order. For an
// odd count the median is the k-th number with k = count / 2 + 1, so stop there. For an even
// count the two middle numbers are needed, so every number is fed, in ascending order, to an
// online-median structure (two heaps that keep the lower half and the upper half), and its median
// after the last number is the answer.
//
// Time: odd count -- O(k log m), k = count / 2 + 1 polls on a heap of m entries; even count --
// O(n log n), every one of the n numbers is polled, O(log m), and added to the online median,
// O(log n).
// Space: odd count -- O(m), the heap; even count -- O(n), the online median keeps every number.
//
// Siblings: search.median.MedianRowSortedKWayMerge also finds the median of sorted rows.

public final class MedianInMSortedArrays {

	public static int median(List<List<Integer>> lists) {
		int n = 0;
		Queue<Node> pq = new PriorityQueue<>();
		for (int i = 0; i < lists.size(); i++) {
			if (lists.get(i).size() > 0) {
				n += lists.get(i).size(); // COUNT: all the numbers
				int val = lists.get(i).get(0);
				pq.offer(new Node(val, i, 1)); // SEED: each list's first number
			}
		}
		if (n % 2 == 0) {
			return onlineMedian(lists, pq); // EVEN: two middle numbers
		}
		int medianIndex = n / 2;
		// this works when the total number of elements is odd
		return kSmallest(lists, pq, medianIndex + 1); // ODD: the one middle number
	}

	private static int onlineMedian(List<List<Integer>> lists, Queue<Node> pq) {
		// one by one get the min element
		// from min heap and replace it
		// with next element of its array
		double median = 0.0;
		OnlineMedianTwoHeapsRemove om = new OnlineMedianTwoHeapsRemove();
		while (!pq.isEmpty()) {
			// get min element and store it in out
			Node node = pq.poll(); // TAKE: the smallest number not yet fed
			int id = node.id;
			int next = node.next;
			om.add(node.val); // FEED: the online median keeps the lower and upper halves
			median = om.median();
			// find the next element that will
			// replace the current root of heap
			// the next element belongs to the
			// same array as the current root
			int size = lists.get(id).size();
			if (next < size) {
				int val = lists.get(id).get(next);
				pq.offer(new Node(val, id, next + 1)); // REFILL: the same list's next number
			}
		}
		return (int) median; // RETURN: the median after the last number, fraction cut off
	}

	private static int kSmallest(List<List<Integer>> lists, Queue<Node> pq, int k) {
		// one by one get the min element
		// from min heap and replace it
		// with next element of its array
		int current = 0, count = 0;
		while (!pq.isEmpty() && count < k) {
			// get min element and store it in out
			Node node = pq.poll(); // TAKE: the smallest number not yet counted
			int id = node.id;
			int next = node.next;
			current = node.val;
			count++; // COUNT: the k-th one taken is the answer
			// find the next element that will
			// replace the current root of heap
			// the next element belongs to the
			// same array as the current root
			int size = lists.get(id).size();
			if (next < size) {
				int val = lists.get(id).get(next);
				pq.offer(new Node(val, id, next + 1)); // REFILL: the same list's next number
			}
		}
		return current; // RETURN: the last number taken
	}

	public static void main(String[] args) {
		// 1, 2, 3, 3, 4, 6, 6, 7, 8
		// median == 4
		List<List<Integer>> lists = new ArrayList<>();
		lists.add(asList(2, 6, 8));
		lists.add(asList(3, 6, 7));
		lists.add(asList(1, 3, 4));
		System.out.println(median(lists)); // 4

		// 1, 2, 3, 3, 4, 6, 6, 7
		// median == (3 + 4)/2 = 3
		List<List<Integer>> lists2 = new ArrayList<>();
		lists2.add(asList(2, 6));
		lists2.add(asList(3, 6, 7));
		lists2.add(asList(1, 3, 4));
		System.out.println(median(lists2)); // 3
	}
}