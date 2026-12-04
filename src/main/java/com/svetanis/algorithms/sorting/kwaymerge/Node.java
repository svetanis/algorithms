package com.svetanis.algorithms.sorting.kwaymerge;

// Node -- not a LeetCode problem: the shared heap entry of the k-way merge files in this package.
//
// One Node stands for one sorted list that still has numbers to give: val is the number the list
// offers now, id is which list it is, next is the index of the number it will offer after that.
// A heap of Nodes, ordered by val alone, always has the smallest offered number on top; taking it
// and putting back the same list's next number is the whole of a k-way merge.
//
// The order compares with Integer.compare, never with a subtraction: val - other.val overflows
// when the two numbers are more than Integer.MAX_VALUE apart and would put them in the wrong order.
//
// Time: O(1) -- per construction and per comparison.
// Space: O(1) -- three ints.

public final class Node implements Comparable<Node> {

	protected int val; // the element to be stored
	protected int id; // index of the array from which the element is taken
	protected int next; // index of the next element to be picked from array

	Node(int value, int id, int next) {
		this.val = value;
		this.id = id;
		this.next = next;
	}

	@Override
	public int compareTo(Node other) {
		return Integer.compare(this.val, other.val); // COMPARE: no subtraction, no overflow
	}
}