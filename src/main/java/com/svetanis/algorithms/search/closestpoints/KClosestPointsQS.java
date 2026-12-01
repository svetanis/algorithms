package com.svetanis.algorithms.search.closestpoints;

import java.util.Arrays;
import java.util.Random;

// 973. K Closest Points to Origin

// Given points[i] = [x, y] on a plane and k, return the k points closest
// to the origin (0, 0), by Euclidean distance, in any order. The answer is
// guaranteed to be unique apart from its order.

// Quickselect on squared distance: one partition puts a random pivot at its
// final index with every closer point before it. If that index is k, the k
// points before it are the answer; otherwise recurse into the one side that
// holds index k. k is an INDEX in the whole array, not a rank inside the
// stretch, so it is never reduced. Rearranges the caller's array.

// Two methods, the same selection:
//   kClosest  -- a two-way partition: closer to the left, the rest to the
//                right, the pivot placed alone between them.
//   kClosest2 -- a three-way partition: closer, EQUAL to the pivot, farther.
//                When index k lands anywhere in the equal block the search
//                stops, so points that tie with the pivot never cost another
//                call.

// Time: O(n) average -- each partition is linear in its stretch, and a random
//   pivot cuts the stretch by a constant fraction on average; O(n^2) worst
// Space: O(log n) average, the recursion. In kClosest, with every distance
//   equal the partition places one point per call, so the recursion is n
//   deep: 10^4 equal points (LC 973's limit) return, 10^5 overflow the
//   stack. kClosest2 puts every equal point in one block and stops at once.

// Siblings, LC 973:
//   KClosestPointsMaxHeap -- a max-heap of k on distance, O(n log k), leaves the input alone.
//   KClosestPointsQS      -- this file: quickselect, O(n) average, rearranges the input.
//   KClosestPointsSort    -- sort every point by distance, O(n log n).
//   pd/                   -- the same problem on Point and Distance classes.

public final class KClosestPointsQS {

	private static Random rand = new Random();

	public static int[][] kClosest(int[][] points, int k) {
		quickSelect(points, 0, points.length - 1, k); // SELECT: the k closest end up in points[0 .. k - 1]
		return Arrays.copyOfRange(points, 0, k); // REPORT the first k slots
	}

	private static void quickSelect(int[][] points, int left, int right, int k) {
		if (left >= right) {
			return; // STOP: one point or none, already in place
		}
		int pivotIndex = left + rand.nextInt(right - left); // PIVOT: random in left .. right - 1
		int pivot = partition(points, left, right, pivotIndex); // PARTITION: the pivot's final index
		if (k < pivot) {
			quickSelect(points, left, pivot - 1, k); // KEEP the left side: index k is before the pivot
		} else if (k > pivot) {
			quickSelect(points, pivot + 1, right, k); // KEEP the right side: k is an index, so it is not reduced
		}
		// k == pivot: STOP, every point before index k is closer than the pivot
	}

	private static int partition(int[][] points, int left, int right, int index) {
		int dist = dist(points[index]); // PIVOT distance, read before the swap moves the point
		swap(points, index, right); // PARK the pivot at the right end
		int pivot = left; // SLOT: where the next closer point goes
		for (int i = left; i < right; i++) {
			if (dist(points[i]) < dist) { // TEST: strictly closer goes left
				swap(points, pivot, i); // MOVE it into the closer block
				pivot++;
			}
		}
		swap(points, pivot, right); // PLACE the pivot after every closer point
		return pivot; // REPORT the pivot's final index
	}

	public static int[][] kClosest2(int[][] points, int k) {
		quickSelect2(points, 0, points.length - 1, k); // SELECT: the k closest end up in points[0 .. k - 1]
		return Arrays.copyOfRange(points, 0, k); // REPORT the first k slots
	}

	private static void quickSelect2(int[][] points, int left, int right, int k) {
		if (left >= right) {
			return; // STOP: one point or none, already in place
		}
		int pivotIndex = left + rand.nextInt(right - left + 1); // PIVOT: random in left .. right
		Block equal = partition2(points, left, right, pivotIndex); // PARTITION: closer | equal | farther
		if (k < equal.first()) {
			quickSelect2(points, left, equal.first() - 1, k); // KEEP the closer block: index k is in it
		} else if (k > equal.last()) {
			quickSelect2(points, equal.last() + 1, right, k); // KEEP the farther block: k is an index, so it is not reduced
		}
		// k inside the equal block: STOP, every point before index k is closer or ties with the pivot
	}

	// closer points to the left, points at the pivot's distance in the middle, farther ones to the right
	private static Block partition2(int[][] points, int left, int right, int index) {
		int dist = dist(points[index]); // PIVOT distance
		int closer = left; // SLOT: where the next closer point goes
		int current = left; // READ: the next point to place
		int farther = right; // SLOT: where the next farther point goes, from the right end
		while (current <= farther) { // WALK until the unread middle is empty
			int d = dist(points[current]);
			if (d < dist) {
				swap(points, closer, current); // MOVE it into the closer block, on the left
				closer++;
				current++;
			} else if (d > dist) {
				swap(points, current, farther); // MOVE it into the farther block, on the right
				farther--; // the point swapped in is unread, so current stays
			} else {
				current++; // KEEP a tying point where it is
			}
		}
		return new Block(closer, farther); // REPORT the equal block
	}

	// the equal block, first and last index inclusive
	private record Block(int first, int last) {
	}

	private static void swap(int[][] points, int i, int j) {
		int[] temp = points[i]; // SWAP through a temporary
		points[i] = points[j];
		points[j] = temp;
	}

	// squared distance from the origin: |x|, |y| <= 10^4 keeps it under 2 * 10^8
	private static int dist(int[] p) {
		return p[0] * p[0] + p[1] * p[1];
	}

	// one point per line, x and y separated by a space, then a blank line
	private static void print(int[][] points) {
		for (int[] p : points) {
			System.out.printf("%d %d %n", p[0], p[1]);
		}
		System.out.println();
	}

	public static void main(String[] args) {
		int[][] points1 = { { 1, 0 }, { 2, 1 }, { 0, 1 } };
		print(kClosest(points1, 2)); // [1, 0] and [0, 1], any order

		int[][] points2 = { { 1, 3 }, { 3, 4 }, { 2, -1 } };
		print(kClosest(points2, 2)); // [2, -1] and [1, 3], any order

		int[][] points3 = { { 1, 1 }, { 2, 2 }, { 3, 3 } };
		print(kClosest(points3, 1)); // [1, 1]

		int[][] points4 = { { 1, 3 }, { -2, 2 } };
		print(kClosest(points4, 1)); // [-2, 2]

		int[][] points5 = { { 4, 4 }, { 2, 4 }, { 8, 1 }, { 3, -5 } };
		print(kClosest(points5, 2)); // [2, 4] and [4, 4], any order
		print(kClosest2(points5, 2)); // [2, 4] and [4, 4], any order

		// 10^5 points at one distance: one three-way partition, one call
		int[][] same = new int[100_000][];
		for (int i = 0; i < same.length; i++) {
			same[i] = new int[] { 1, 1 };
		}
		System.out.println(kClosest2(same, 50_000).length); // 50000
	}
}
