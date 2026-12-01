package com.svetanis.algorithms.search.closestpoints;

import static java.util.Comparator.comparingInt;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

// 973. K Closest Points to Origin

// Given points[i] = [x, y] on a plane and k, return the k points closest
// to the origin (0, 0), by Euclidean distance, in any order.

// "Closest" is a smallest question, so keep the k closest seen so far in
// a MAX-heap on distance: its top is the farthest of them, the one to
// throw out when a closer point arrives. Squared distance x*x + y*y
// orders points the same as the real distance, with no square root.

// Three methods, the same heap:
//   kClosest(int[][], k)            -- seeds the first k points, then
//                                      swaps the top for any closer point.
//   kClosest2(int[][], k)           -- adds every point and polls the top
//                                      whenever the heap passes k.
//   kClosest(List<List<Integer>>, k) -- kClosest on points given as lists.

// Time: O(n log k) -- every point costs at most one add and one poll on a
//   heap of k (k + 1 for an instant in kClosest2)
// Space: O(k)

// Siblings:
//   KClosestPointsQS -- quickselect on distance, O(n) on average.
//   KClosestPointsSort -- sort every point by distance, O(n log n).
//   pd/ -- the same problem on a Point class.

public final class KClosestPointsMaxHeap {

	public static int[][] kClosest(int[][] points, int k) {
		Queue<int[]> pq = new PriorityQueue<>(comparingInt((int[] p) -> dist(p)).reversed()); // HEAP: farthest on top
		for (int i = 0; i < k; i++) {
			pq.add(points[i]); // SEED: the first k points
		}
		for (int i = k; i < points.length; i++) {
			int[] p = points[i];
			if (dist(p) < dist(pq.peek())) { // TEST: closer than the farthest kept?
				pq.poll(); // EVICT the farthest
				pq.add(p); // KEEP the closer point
			}
		}
		return drain(pq, k); // REPORT
	}

	public static int[][] kClosest2(int[][] points, int k) {
		Queue<int[]> pq = new PriorityQueue<>(comparingInt((int[] p) -> dist(p)).reversed()); // HEAP: farthest on top
		for (int[] point : points) {
			pq.add(point); // ADD every point
			if (pq.size() > k) {
				pq.poll(); // EVICT the farthest of k + 1
			}
		}
		return drain(pq, k); // REPORT
	}

	public static List<List<Integer>> kClosest(List<List<Integer>> points, int k) {
		Queue<List<Integer>> pq = new PriorityQueue<>(comparingInt((List<Integer> p) -> dist(p)).reversed()); // HEAP: farthest on top
		for (int i = 0; i < k; i++) {
			pq.add(points.get(i)); // SEED: the first k points
		}
		for (int i = k; i < points.size(); i++) {
			List<Integer> p = points.get(i);
			if (dist(p) < dist(pq.peek())) { // TEST: closer than the farthest kept?
				pq.poll(); // EVICT the farthest
				pq.add(p); // KEEP the closer point
			}
		}
		// the max heap polls farthest first, so append and
		// reverse once. inserting at index 0 shifts the whole
		// list on every poll - O(k^2) for the same k elements
		List<List<Integer>> list = new ArrayList<>();
		while (!pq.isEmpty()) {
			list.add(pq.poll()); // DRAIN farthest first
		}
		Collections.reverse(list); // REPORT closest first
		return list;
	}

	private static int[][] drain(Queue<int[]> pq, int k) {
		int[][] a = new int[k][];
		for (int i = 0; i < k; i++) {
			a[i] = pq.poll(); // DRAIN: farthest first
		}
		return a;
	}

	// squared distance from the origin: |x|, |y| <= 10^4 keeps it under 2 * 10^8
	private static int dist(int[] p) {
		return p[0] * p[0] + p[1] * p[1];
	}

	private static int dist(List<Integer> p) {
		return p.get(0) * p.get(0) + p.get(1) * p.get(1);
	}

	private static void print(int[][] points) {
		List<String> parts = new ArrayList<>();
		for (int[] p : points) {
			parts.add(Arrays.toString(p));
		}
		System.out.println(String.join(" ", parts));
	}

	public static void main(String[] args) {
		int[][] points1 = { { 1, 0 }, { 2, 1 }, { 0, 1 } };
		print(kClosest(points1, 2)); // [1, 0] [0, 1]
		print(kClosest2(points1, 2));
		System.out.println(kClosest(List.of(List.of(1, 0), List.of(2, 1), List.of(0, 1)), 2));

		int[][] points2 = { { 1, 3 }, { 3, 4 }, { 2, -1 } };
		print(kClosest(points2, 2)); // [1, 3] [2, -1]
		print(kClosest2(points2, 2));
		System.out.println(kClosest(List.of(List.of(1, 3), List.of(3, 4), List.of(2, -1)), 2));

		int[][] points3 = { { 1, 1 }, { 2, 2 }, { 3, 3 } };
		print(kClosest(points3, 1)); // [1, 1]
		print(kClosest2(points3, 1));

		int[][] points4 = { { 1, 3 }, { -2, 2 } };
		print(kClosest(points4, 1)); // [-2, 2]
		print(kClosest2(points4, 1));

		int[][] points5 = { { 4, 4 }, { 2, 4 }, { 8, 1 }, { 3, -5 } };
		print(kClosest(points5, 2)); // [4, 4] [2, 4]
		print(kClosest2(points5, 2));
		System.out.println(kClosest(List.of(List.of(4, 4), List.of(2, 4), List.of(8, 1), List.of(3, -5)), 2));
	}
}
