package com.svetanis.algorithms.sorting.kwaymerge;

import java.util.PriorityQueue;
import java.util.Queue;

// 378. Kth Smallest Element in a Sorted Matrix
//
// Input: matrix, n x n, every row sorted ascending and every column sorted ascending; k. Returns
// the k-th smallest number in the whole matrix, counting repeats (not the k-th distinct one). On
// LeetCode: 1 <= n <= 300, -10^9 <= matrix[i][j] <= 10^9, 1 <= k <= n^2.
//
// The one idea: one heap entry (a Node) stands for one row that still has numbers: the number it
// offers now, which row it is, and the index of the number after that. The top of the heap is the
// smallest number any row offers now, and since each row is sorted, it is the smallest number not
// yet counted. Take the top k times; the last one taken is the answer. Each time, the same row
// offers its next number.
//
// Only the first k rows are seeded, and that is where the sorted columns are used: the first
// number of each row grows down the matrix, so row k and beyond cannot hold any of the k smallest.
// With rows sorted but columns not, seed every row; otherwise {{1, 9}, {0, 2}} with k = 1 returns 1.
//
// Time: O(k log min(k, n)) -- min(k, n) entries seeded, then k polls and at most k offers, each
// O(log min(k, n)) on a heap of at most min(k, n) entries.
// Space: O(min(k, n)) -- the heap.
//
// Siblings: search.binary.matrix.KSmallestInMSortedMatrixBinary solves the same problem by
// binary search on the value instead of a heap. KSmallestInMSortedArrays is this loop over lists.

public final class KSmallestInMSortedMatrixPQ {

	public static int kSmallest(int[][] matrix, int k) {
		Queue<Node> pq = init(matrix, k);
		return kSmallest(matrix, pq, k);
	}

	private static Queue<Node> init(int[][] matrix, int k) {
		Queue<Node> pq = new PriorityQueue<>();
		// the `i < k` bound is where the SORTED COLUMNS are used: it seeds only
		// the first k rows, which is safe only because column order makes
		// matrix[i][0] ascending in i, so rows k and beyond cannot hold any of
		// the k smallest. with rows sorted but columns not, drop the bound and
		// seed every row -- otherwise {{1, 9}, {0, 2}} with k = 1 returns 1
		for (int i = 0; i < matrix.length && i < k; i++) {
			int val = matrix[i][0];
			pq.offer(new Node(val, i, 1)); // SEED: the first number of each of the first k rows
		}
		return pq;
	}

	private static int kSmallest(int[][] matrix, Queue<Node> pq, int k) {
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
			int size = matrix[node.id].length;
			if (node.next < size) {
				int val = matrix[node.id][node.next];
				int next = node.next + 1;
				pq.offer(new Node(val, node.id, next)); // REFILL: the same row's next number
			}
		}
		return current; // RETURN: the last number taken
	}

	public static void main(String[] args) {
		int[][] m1 = {{1, 5, 9}, {10, 11, 13}, {12, 13, 15}};
		System.out.println(kSmallest(m1, 8)); // 13

		int[][] m2 = {{-5}};
		System.out.println(kSmallest(m2, 1)); // -5

		int[][] m3 = {{1, 2}, {1, 3}};
		System.out.println(kSmallest(m3, 2)); // 1
	}
}