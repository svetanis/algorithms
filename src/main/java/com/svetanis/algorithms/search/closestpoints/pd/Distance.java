package com.svetanis.algorithms.search.closestpoints.pd;

// One point's squared distance from the origin, and where that point sits in
// the input list -- the key computed once, kept beside the point it belongs to.

// A comparator that recomputes a distance on every comparison does that work
// O(log k) times per heap insertion; carrying it here computes it once per
// point. KClosestPointsPQ and KClosestPoints order these, then use index to
// fetch the point back. Distances.distances builds the list.

// Siblings in pd/: Point -- a point that orders itself by distance instead,
// recomputing it on every comparison (used by KClosestPointsQS).

public final class Distance implements Comparable<Distance> {

	protected int dist;
	protected int index;

	public Distance(int dist, int index) {
		this.dist = dist;
		this.index = index;
	}

	@Override
	public int compareTo(Distance other) {
		return Integer.compare(this.dist, other.dist); // ORDER: by distance only, closer first
	}
}