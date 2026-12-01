package com.svetanis.algorithms.search.closestpoints.pd;

import static java.lang.Math.pow;

// A point on the plane that orders itself by squared distance from the origin,
// written as the type would be written properly, given time. Used only by
// KClosestPointsQS; the other pd/ files use java.awt.Point on purpose, the
// type a submission would reach for.

// compareTo recomputes both distances on every comparison -- two new origin
// points and four pow calls each time. Distance is the alternative that
// computes the key once and keeps it beside the point.

public final class Point implements Comparable<Point> {

	protected int x;
	protected int y;

	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}

	@Override
	public int compareTo(Point other) {
		double d1 = dist(this, new Point(0, 0)); // MEASURE this point
		double d2 = dist(other, new Point(0, 0)); // MEASURE the other
		if (d1 < d2) {
			return -1; // ORDER: closer first
		}
		if (d1 == d2) {
			return 0; // TIE: the same distance
		}
		return 1;
	}

	private double dist(Point p1, Point p2) {
		int dx = p1.x - p2.x;
		int dy = p1.y - p2.y;
		return pow(dx, 2) + pow(dy, 2); // SQUARED distance -- no square root, the order is the same
	}

	@Override
	public String toString() {
		return "[x=" + x + ", y=" + y + "]";
	}
}