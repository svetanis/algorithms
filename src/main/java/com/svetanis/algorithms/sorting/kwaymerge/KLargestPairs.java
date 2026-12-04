package com.svetanis.algorithms.sorting.kwaymerge;

import static java.util.Comparator.comparingInt;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

// K pairs with the largest sums -- not a LeetCode submission (LeetCode 373, Find K Pairs with
// Smallest Sums, is the mirror: ascending arrays, smallest sums).
//
// Input: a1 and a2, two arrays sorted in descending order; k with 1 <= k <= a1.length * a2.length.
// A pair is one number from a1 and one from a2. Returns k pairs whose sums are the k largest, as
// {from a1, from a2}, in no particular order. Values are assumed to be at most 10^9 in absolute
// value, so a sum fits in an int (LeetCode 373 allows the same range).
//
// The one idea: one heap entry holds one pair, and the heap is ordered by sum with the smallest
// sum on top, so the top is the weakest pair kept so far. A new pair either beats the top, which
// then leaves, or is not worth keeping. Only the first k numbers of each array can matter: both
// arrays are descending, so a pair using a1[i] with i >= k has at least k pairs above it (the same
// a2 number with a1[0..k-1]), and the same holds for a2.
//
// Time: O(min(n, k) * min(m, k) * log k) -- n = a1.length, m = a2.length; every pair of the first
// min(n, k) and min(m, k) numbers is tried, at O(log k) for one heap operation.
// Space: O(k) -- the heap.

public final class KLargestPairs {

	public static List<int[]> kLargestPairs(int[] a1, int[] a2, int k) {
		Queue<int[]> pq = new PriorityQueue<>(bySum()); // the weakest kept pair on top
		for (int i = 0; i < a1.length && i < k; i++) {
			for (int j = 0; j < a2.length && j < k; j++) {
				if (pq.size() < k) {
					pq.offer(new int[] { a1[i], a2[j] }); // KEEP: until k pairs are held
				} else {
					int sum = a1[i] + a2[j];
					int[] top = pq.peek();
					int tps = top[0] + top[1];
					if (sum > tps) { // REPLACE: the new pair beats the weakest kept one
						pq.poll();
						pq.offer(new int[] { a1[i], a2[j] });
					}
				}
			}
		}
		return new ArrayList<>(pq); // RETURN: heap order, not sorted
	}

	private static Comparator<int[]> bySum() {
		return comparingInt(p -> p[0] + p[1]);
	}

	private static String show(List<int[]> pairs) {
		List<String> parts = new ArrayList<>();
		for (int[] p : pairs) {
			parts.add("(" + p[0] + ", " + p[1] + ")");
		}
		return parts.toString();
	}

	public static void main(String[] args) {
		int[] a1 = { 9, 8, 2 };
		int[] a2 = { 6, 3, 1 };
		System.out.println(show(kLargestPairs(a1, a2, 3))); // [(9, 3), (9, 6), (8, 6)]
	}
}