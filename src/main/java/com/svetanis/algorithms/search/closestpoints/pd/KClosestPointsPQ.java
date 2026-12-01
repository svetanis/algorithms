package com.svetanis.algorithms.search.closestpoints.pd;

import static com.svetanis.algorithms.search.closestpoints.pd.Distances.distances;
import static java.util.Collections.reverse;
import static java.util.Comparator.comparingInt;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

// given an array of points in a 2D plane,
// find K closest points to the origin
// (LC 973's problem, on a List<java.awt.Point>; 1 <= k <= points.size(),
// returned closest first)

// "Closest" is a smallest question, so keep the k closest seen so far in a
// MAX-heap on distance: its top is the farthest of them, the one to throw
// out when a closer point arrives. Each distance is computed once, into a
// Distance key, so the comparator reads a field instead of recomputing.

// Time complexity: O(n * log k) -- n keys, then at most one poll and one add
//   per point on a heap of k
// Space complexity: O(k) for the heap, plus O(n) for the keys

// Siblings in pd/:
//   KClosestPoints   -- the same Distance keys, by quickselect, O(n) average.
//   KClosestPointsQS -- quickselect on pd/Point itself, recomputing distances.
// The parent package solves LC 973 on int[][]: KClosestPointsMaxHeap is this
// heap there, recomputing the distance in its comparator.

public final class KClosestPointsPQ {

	public static List<Point> kClosest(List<Point> points, int k) {
		List<Distance> distances = distances(points); // KEYS: each point's distance, computed once
		Queue<Distance> pq = priorityQueue(distances, k); // SEED: the first k keys
		// go through the remaining points of the input array,
		// if a point is closer to the origin than the top point
		// of the max heap, remove the top point from heap and add
		// the point from the input
		for (int i = k; i < distances.size(); i++) {
			Distance distance = distances.get(i);
			if (distance.dist < pq.peek().dist) { // TEST: closer than the farthest kept?
				pq.poll(); // EVICT the farthest
				pq.add(distance); // KEEP the closer one
			}
		}
		return kClosest(pq, points);
	}

	private static Queue<Distance> priorityQueue(List<Distance> distances, int k) {
		Queue<Distance> pq = new PriorityQueue<>(comparingInt((Distance d) -> d.dist).reversed()); // HEAP: max-heap, the farthest on top
		// put first k points in the max heap
		for (int i = 0; i < k; i++) {
			pq.add(distances.get(i)); // SEED: k > the number of points reads past the end here
		}
		return pq;
	}

	private static List<Point> kClosest(Queue<Distance> pq, List<Point> points) {
		List<Point> list = new ArrayList<>();
		// the max heap polls farthest first, so append and
		// reverse once. inserting at index 0 shifts the whole
		// list on every poll - O(k^2) for the same k elements
		while (!pq.isEmpty()) {
			int index = pq.poll().index; // DRAIN: farthest first
			list.add(points.get(index)); // MAP the key back to its point
		}
		reverse(list); // REPORT closest first
		return list;
	}

	// every point followed by a space, then a line break
	private static void print(List<Point> points) {
		for (Point p : points) {
			System.out.printf("%s ", p);
		}
		System.out.println();
	}

	public static void main(String[] args) {
		List<Point> points1 = points1();
		print(kClosest(points1, 2)); // [x=0, y=1], [x=1, y=0]

		List<Point> points2 = points2();
		print(kClosest(points2, 2)); // [x=2, y=-1], [x=1, y=3]

		List<Point> points3 = points3();
		print(kClosest(points3, 1)); // [x=1, y=1]

		List<Point> points4 = points4();
		print(kClosest(points4, 1)); // [x=-2, y=2]

		List<Point> points5 = points5();
		print(kClosest(points5, 2)); // [x=2, y=4], [4, 4]
	}

	private static List<Point> points1() {
		List<Point> list = new ArrayList<>();
		list.add(new Point(1, 0));
		list.add(new Point(2, 1));
		list.add(new Point(0, 1));
		return list;
	}

	private static List<Point> points2() {
		List<Point> list = new ArrayList<>();
		list.add(new Point(1, 3));
		list.add(new Point(3, 4));
		list.add(new Point(2, -1));
		return list;
	}

	private static List<Point> points3() {
		List<Point> list = new ArrayList<>();
		list.add(new Point(1, 1));
		list.add(new Point(2, 2));
		list.add(new Point(3, 3));
		return list;
	}

	private static List<Point> points4() {
		List<Point> list = new ArrayList<>();
		list.add(new Point(1, 3));
		list.add(new Point(-2, 2));
		return list;
	}

	private static List<Point> points5() {
		List<Point> list = new ArrayList<>();
		list.add(new Point(4, 4));
		list.add(new Point(2, 4));
		list.add(new Point(8, 1));
		list.add(new Point(3, -5));
		return list;
	}

}
