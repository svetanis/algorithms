package com.svetanis.algorithms.sorting.kwaymerge.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

// Merge k sorted lists of any Comparable type -- not a LeetCode submission (the same merge as
// LeetCode 23, Merge k Sorted Lists; see kwaymerge.MergeKSorted).
//
// Input: lists, k lists of values, each sorted ascending, any of them possibly empty. Returns one
// sorted list holding every value of every list.
//
// The one idea: one heap entry (an Entry) stands for one list that still has values: the value it
// offers now and the rest of the list as an iterator. The top of the heap is the smallest value
// any list offers now, and since each list is sorted, it is the smallest value not yet written
// out -- so it can be written out at once, and never needs undoing. Then the same list offers its
// following value, and goes back into the heap if it has one.
//
// Time: O(n log k) -- n values in all, each polled once and offered once, O(log k) each, with at
// most k entries in the heap.
// Space: O(k) -- the heap holds one entry per list; the output list is not counted.
//
// Siblings: kwaymerge.MergeKSorted is the same merge over List<List<Integer>> with a Node and
// list indexes. RoundRobin in this package reuses merge(queue) with a plain queue in the heap's
// place.

public final class KwayMerge {

  public static <C extends Comparable<C>> List<C> merge(List<List<C>> lists) {
    Queue<Entry<C>> queue = init(lists);
    return merge(queue);
  }

  public static <C extends Comparable<C>> List<C> merge(Queue<Entry<C>> queue) {
    List<C> list = new ArrayList<>();
    while (!queue.isEmpty()) {
      list.add(nextSmallest(queue)); // RECORD: the value the queue serves first
    }
    return list;
  }

  public static <C extends Comparable<C>> C nextSmallest(Queue<Entry<C>> queue) {
    Entry<C> entry = queue.poll(); // TAKE: the front of the queue
    C value = entry.getValue();
    if (entry.readNext()) {
      queue.offer(entry); // REFILL: the same list, with its following value
    }
    return value;
  }

  private static <C extends Comparable<C>> Queue<Entry<C>> init(List<List<C>> lists) {
    Queue<Entry<C>> queue = new PriorityQueue<>();
    for (List<C> list : lists) {
      Iterator<C> iter = list.iterator();
      if (iter.hasNext()) {
        queue.offer(new Entry<>(iter.next(), iter)); // SEED: each list's first value
      }
    }
    return queue;
  }

  private static List<List<Integer>> build() {
    List<List<Integer>> lists = new ArrayList<>();
    lists.add(new ArrayList<>(List.of(1, 3, 5, 7, 9)));
    lists.add(new ArrayList<>(List.of(2, 4, 6, 8, 10)));
    lists.add(new ArrayList<>(List.of(0, 1, 2, 3, 4, 5)));
    return lists;
  }

  public static void main(String[] args) {
    List<List<Integer>> lists = build();
    System.out.println(merge(lists)); // [0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 7, 8, 9, 10]
  }
}
