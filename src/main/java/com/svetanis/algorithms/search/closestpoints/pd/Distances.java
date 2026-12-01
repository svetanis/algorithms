package com.svetanis.algorithms.search.closestpoints.pd;

import static java.lang.Math.pow;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

// Turns a list of points into a list of Distance keys: each point's squared
// distance from the origin, computed once, with the point's index so the
// point can be fetched back after the keys are ordered.

// java.awt.Point is imported on purpose: the JDK type is what a submission
// would reach for. pd/Point is the hand-written version, used only by
// KClosestPointsQS.

// Time: O(n) -- one distance per point
// Space: O(n) -- one Distance per point

// Used by: KClosestPointsPQ, KClosestPoints.

public final class Distances {

	public static List<Distance> distances(List<Point> points) {
		List<Distance> list = new ArrayList<>();
		for (int i = 0; i < points.size(); i++) {
			int dto = distToOrigin(points.get(i)); // KEY: the squared distance, once per point
			list.add(new Distance(dto, i)); // KEEP it beside the point's index
		}
		return list; // REPORT
	}

	private static int distToOrigin(Point p) {
		return dist(p, new Point(0, 0)); // MEASURE against the origin
	}

	private static int dist(Point p1, Point p2) {
		double dx = p1.getX() - p2.getX();
		double dy = p1.getY() - p2.getY();
		return (int) (pow(dx, 2) + pow(dy, 2)); // SQUARED distance -- no square root, the order is the same
	}
}
