package com.svetanis.algorithms.sorting.kwaymerge.iterator;

import java.util.Iterator;

// Entry -- not a LeetCode problem: the shared heap entry of the k-way merge files in this package.
//
// One Entry stands for one sorted source that still has values to give: value is the value it
// offers now, and iter is the rest of that source. A heap of Entries, ordered by value alone,
// always has the smallest offered value on top; taking it and calling readNext() on the same
// Entry, which loads the source's following value, is the whole of a k-way merge. Unlike the
// Node of the parent package, one Entry is changed in place by readNext(), so it must be out of
// the heap while it is advanced and offered back afterwards.
//
// Time: O(1) -- per readNext and per comparison.
// Space: O(1) -- one value and a reference to the iterator.
//
// Siblings: kwaymerge.Node is the same idea over lists of ints, with an index instead of an
// iterator.

public final class Entry<C extends Comparable<C>> implements Comparable<Entry<C>> {

  private C value;
  private Iterator<C> iter;

  public Entry(C value, Iterator<C> iter) {
    this.value = value;
    this.iter = iter;
  }

  public C getValue() {
    return this.value;
  }

  public boolean readNext() {
    if (iter.hasNext()) {
      value = iter.next(); // ADVANCE: load the source's following value
      return true;
    } else {
      return false; // the source has run out
    }
  }

  @Override
  public int compareTo(Entry<C> other) {
    return value.compareTo(other.value); // COMPARE: by the value offered now
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }
}