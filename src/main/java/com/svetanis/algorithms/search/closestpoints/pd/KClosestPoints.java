package com.svetanis.algorithms.search.closestpoints.pd;

import static com.svetanis.algorithms.search.closestpoints.pd.Distances.distances;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

// given an array of points in a 2D plane,
// find K closest points to the origin
// (LC 973's problem, on a List<java.awt.Point>; 1 <= k <= points.size(),
// any order, and a tie at the kth place may go either way)

// Quickselect on Distance keys: each point's squared distance is computed
// once, up front, and the partition reads that field. A random pivot lands
// at its final place with every key no farther than it on its left; k is a
// RANK inside the current stretch, so moving right subtracts the stretch
// left behind. The k closest end up first in the key list, and each key's
// index fetches its point. The caller's list is not touched.

// Time complexity: O(n) average -- each partition is linear in its stretch
// Worst case: O(n^2), e.g. every distance equal: the pivot lands at the right
//   end and each call drops one key
// Space: O(n) for the keys, plus the recursion -- O(log n) average, n deep
//   in the worst case: 10^4 equal distances with k = 1 return, 10^5 overflow
//   the stack. A three-way partition finishes them in one pass: kClosest2.

// Two methods, the same selection:
//   kClosest  -- a two-way partition: no farther than the pivot to the left.
//   kClosest2 -- a three-way partition: closer, EQUAL to the pivot, farther.
//                When rank k lands anywhere in the equal block the search
//                stops, so 10^5 equal distances return after one call.

// Siblings in pd/:
//   KClosestPointsPQ -- the same Distance keys in a max-heap of k, O(n log k).
//   KClosestPointsQS -- quickselect on pd/Point itself, recomputing distances.
// The parent package solves LC 973 on int[][]: KClosestPointsMaxHeap,
// KClosestPointsQS, KClosestPointsSort.

public final class KClosestPoints {

	private static final Random GENERATOR = new Random();

	public static List<Point> kClosest(List<Point> points, int k) {
		List<Distance> distances = distances(points); // KEYS: each point's distance, computed once
		int pivot = select(distances, 0, distances.size() - 1, k); // SELECT: the k closest keys end up in 0 .. pivot
		List<Point> list = new ArrayList<>();
		for (int i = 0; i <= pivot; i++) {
			list.add(points.get(distances.get(i).index)); // MAP each key back to its point
		}
		return list; // REPORT
	}

	private static int select(List<Distance> distances, int left, int right, int k) {
		int index = randomIndex(left, right); // PIVOT: random in left .. right
		int pivot = partition(distances, left, right, index); // PARTITION: the pivot's final index
		int dist = pivot - left + 1; // RANK of the pivot inside this stretch
		if (dist == k) {
			return pivot; // REPORT: the pivot is the kth closest of the stretch
		} else if (k < dist) {
			// pivot - 1: the pivot is placed and is not the kth. keeping it
			// hands back the same stretch whenever the pivot is its farthest
			// point, and with a tie at the kth place that never ends
			return select(distances, left, pivot - 1, k); // KEEP the left side
		} else {
			return select(distances, pivot + 1, right, k - dist); // KEEP the right side: k is a rank, so drop the dist passed
		}
	}

	// smaller elements to the left
	private static int partition(List<Distance> distances, int left, int right, int index) {
		int i = left; // SLOT: where the next key no farther than the pivot goes
		Collections.swap(distances, right, index); // PARK the pivot at the right end
		Distance pivot = distances.get(right);
		for (int j = left; j < right; ++j) {
			if (distances.get(j).compareTo(pivot) < 1) { // TEST: no farther than the pivot (< 1 means <= 0) goes left
				Collections.swap(distances, i, j); // MOVE it into the left block
				i++;
			}
		}
		// move pivot to its final place
		Collections.swap(distances, i, right); // PLACE the pivot after every key no farther than it
		return i; // REPORT the pivot's final index
	}

	private static int select2(List<Distance> distances, int left, int right, int k) {
		Block equal = partition2(distances, left, right, randomIndex(left, right)); // PARTITION: closer | equal | farther
		int closer = equal.first() - left; // COUNT: strictly closer than the pivot
		int notFarther = equal.last() - left + 1; // COUNT: the closer ones plus the ties
		if (k <= closer) {
			return select2(distances, left, equal.first() - 1, k); // KEEP the closer block: rank k is in it
		}
		if (k <= notFarther) {
			return left + k - 1; // REPORT: rank k lands in the equal block, every key before it is closer or ties
		}
		return select2(distances, equal.last() + 1, right, k - notFarther); // KEEP the farther block: k is a rank, so drop the notFarther passed
	}

	// closer to the left, ties with the pivot in the middle, farther to the right
	private static Block partition2(List<Distance> distances, int left, int right, int index) {
		Distance pivot = distances.get(index); // PIVOT, read before anything moves
		int closer = left; // SLOT: where the next closer one goes
		int current = left; // READ: the next one to place
		int farther = right; // SLOT: where the next farther one goes, from the right end
		while (current <= farther) { // WALK until the unread middle is empty
			int c = distances.get(current).compareTo(pivot);
			if (c < 0) {
				Collections.swap(distances, closer, current); // MOVE it into the closer block, on the left
				closer++;
				current++;
			} else if (c > 0) {
				Collections.swap(distances, current, farther); // MOVE it into the farther block, on the right
				farther--; // the one swapped in is unread, so current stays
			} else {
				current++; // KEEP a tie where it is
			}
		}
		return new Block(closer, farther); // REPORT the equal block
	}

	// the equal block, first and last index inclusive
	private record Block(int first, int last) {
	}

	private static int randomIndex(int left, int right) {
		return GENERATOR.nextInt(right - left + 1) + left; // PICK: right included
	}

	public static List<Point> kClosest2(List<Point> points, int k) {
		List<Distance> distances = distances(points); // KEYS: each point's distance, computed once
		int last = select2(distances, 0, distances.size() - 1, k); // SELECT: the k closest keys end up in 0 .. last
		List<Point> list = new ArrayList<>();
		for (int i = 0; i <= last; i++) {
			list.add(points.get(distances.get(i).index)); // MAP each key back to its point
		}
		return list; // REPORT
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

		List<Point> tied = List.of(new Point(1, 1), new Point(1, 1));
		print(kClosest(tied, 1)); // [x=1, y=1] -- either one
		print(kClosest2(points5(), 2)); // [x=2, y=4], [4, 4]

		List<Point> same = new ArrayList<>();
		for (int i = 0; i < 100_000; i++) {
			same.add(new Point(1, 1));
		}
		System.out.println(kClosest2(same, 1).size()); // 1 -- one three-way partition, one call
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
