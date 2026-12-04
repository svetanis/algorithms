package com.svetanis.algorithms.sorting.kwaymerge;

import static java.lang.Integer.MAX_VALUE;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;

// Merge k sorted arrays of one equal length -- not a LeetCode submission (the same merge as
// LeetCode 23, over int[] rows instead of linked lists).
//
// Input: a, k rows of n numbers each, n >= 1, every row sorted ascending. Returns one sorted
// int[] of the k * n numbers.
//
// The one idea: one heap entry (a Node) stands for one row that still has numbers: the number it
// offers now, which row it is, and the index of the number after that. The top of the heap is the
// smallest number any row offers now, and since each row is sorted, it is the smallest number not
// yet written out -- so it can be written out at once, and never needs undoing. Then the same
// row offers its next number. A row that has run out offers Integer.MAX_VALUE instead, so it sits
// at the bottom of the heap; exactly k * n numbers are taken, so a row never gives out more than
// it has, and a real number equal to MAX_VALUE merges to the same output.
//
// Time: O(n * k * log k) -- k * n numbers, each one poll and one offer on a heap of k entries.
// Space: O(k) -- the heap; the output array is not counted.
//
// Siblings: MergeKSorted is the same merge over lists of any lengths, one new Node per refill and
// no sentinel.

public final class MergeKSortedArrays {

	public static int[] merge(int[][] a) {
		Queue<Node> pq = init(a);
		return merge(a, pq);
	}

	private static Queue<Node> init(int[][] a) {
		Queue<Node> pq = new PriorityQueue<>();
		for (int i = 0; i < a.length; i++) {
			Node node = new Node(a[i][0], i, 1);
			pq.offer(node); // SEED: each row's first number
		}
		return pq;
	}

	private static int[] merge(int[][] a, Queue<Node> pq) {
		int k = a.length;
		int n = a[0].length;

		// one by one get the min element
		// from min heap and replace it
		// with next element of its array
		int[] merged = new int[n * k];
		for (int i = 0; i < merged.length; i++) {
			// get min element and store it in out
			Node node = pq.poll(); // TAKE: the smallest number any row offers
			merged[i] = node.val; // RECORD

			// find the next element that will
			// replace the current root of heap
			// the next element belongs to the
			// same array as the current root
			if (node.next < n) {
				node.val = a[node.id][node.next]; // REFILL: the same row's next number
				node.next += 1;
			} else { // root was the last element of its array
				node.val = MAX_VALUE; // SENTINEL: this row has nothing more to offer
			}
			pq.offer(node);
		}
		return merged;
	}

	public static void main(String[] args) {
		int[][] a = { { 2, 6, 12, 34 }, { 1, 9, 20, 1000 }, { 23, 34, 90, 2000 } };
		System.out.println(Arrays.toString(merge(a))); // [1, 2, 6, 9, 12, 20, 23, 34, 34, 90, 1000, 2000]

		int[][] edge = { { MAX_VALUE }, { 5 }, { MAX_VALUE } };
		System.out.println(Arrays.toString(merge(edge))); // [5, 2147483647, 2147483647]
	}
}