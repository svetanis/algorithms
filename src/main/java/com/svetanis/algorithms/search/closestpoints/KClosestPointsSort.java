package com.svetanis.algorithms.search.closestpoints;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// 973. K Closest Points to Origin

// Given points[i] = [x, y] on a plane and k, return the k points closest
// to the origin (0, 0), by Euclidean distance, in any order. The answer is
// guaranteed to be unique apart from its order.

// Sort every point by squared distance x*x + y*y -- the same order as the real
// distance, with no square root -- and take the first k. The baseline to say
// first. It ranks all n points when only k were asked for.

// Two methods, the same sort:
//   kClosest  -- sorts the caller's array in place, and the comparator
//                recomputes both distances on every comparison, in int:
//                safe only because |x|, |y| <= 10^4.
//   kClosest2 -- computes each distance ONCE, in long, and carries it next
//                to its point in a record; the comparator only reads it.
//                Leaves the caller's array alone.

// Time complexity: O(n * log n) -- one sort of n points
// Space complexity: O(n) -- the object sort (TimSort) may use a buffer of up
//   to n / 2 references; kClosest2 also holds one record per point

// Siblings, LC 973:
//   KClosestPointsMaxHeap -- a max-heap of k on distance, O(n log k), leaves the input alone.
//   KClosestPointsQS      -- quickselect, O(n) average, rearranges the input.
//   KClosestPointsSort    -- this file: sort everything, O(n log n).
//   pd/                   -- the same problem on Point and Distance classes.

public final class KClosestPointsSort {

	public static int[][] kClosest(int[][] points, int k) {
		Arrays.sort(points, (point1, point2) -> { // SORT every point by squared distance, in the caller's array
			// Calculate the squared distance for the first point from the origin
			int distance1 = point1[0] * point1[0] + point1[1] * point1[1];
			// Calculate the squared distance for the second point from the origin
			int distance2 = point2[0] * point2[0] + point2[1] * point2[1];
			// Compare the two distances
			return distance1 - distance2; // ORDER: closer first -- cannot overflow, both are at most 2 * 10^8 when |x|, |y| <= 10^4
		});

		// Return the first k elements of the sorted array, which are the k closest to the origin
		return Arrays.copyOfRange(points, 0, k); // REPORT the first k
	}

	public static int[][] kClosest2(int[][] points, int k) {
		List<PointWithDistance> distances = new ArrayList<>();
		for (int[] point : points) {
			long x = point[0]; // WIDEN before multiplying, so no coordinate can overflow the square
			long y = point[1];
			distances.add(new PointWithDistance(x * x + y * y, point)); // PAIR: the distance, computed once, beside its point
		}
		distances.sort(Comparator.comparingLong(PointWithDistance::squaredDistance)); // SORT by the stored distance, no subtraction
		int[][] result = new int[k][];
		for (int i = 0; i < k; i++) {
			result[i] = distances.get(i).point(); // REPORT the first k
		}
		return result;
	}

	// a point and its squared distance from the origin, computed once
	private record PointWithDistance(long squaredDistance, int[] point) {
	}

	// one point per line, x and y separated by a space, then a blank line
	private static void print(int[][] points) {
		for (int[] p : points) {
			System.out.printf("%d %d %n", p[0], p[1]);
		}
		System.out.println();
	}

	public static void main(String[] args) {
		int[][] grid1 = { { 1, 3 }, { -2, 2 } };
		print(kClosest(grid1, 1)); // [-2,2]
		print(kClosest2(grid1, 1)); // [-2,2]

		int[][] grid2 = { { 3, 3 }, { 5, -1 }, { -2, 4 } };
		print(kClosest(grid2, 2)); // [3,3], [-2,4]
		print(kClosest2(grid2, 2)); // [3,3], [-2,4]
	}

}
