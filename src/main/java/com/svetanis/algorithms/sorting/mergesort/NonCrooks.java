package com.svetanis.algorithms.sorting.mergesort;

// Names in exactly one of two sorted lists (an algorithms-course exercise; no LeetCode number)
//
// Array a1 holds the names of people who work at Cornell, in alphabetical order. Array a2 holds
// the names of people on welfare at Ithaca, in alphabetical order. Neither array contains
// duplicates, and both are increasing (here the names are numbers). Returns how many people
// appear in at least one array but not in both -- the people who are presumably not crooks.
// If a value repeats within an array, each equal pair across the arrays cancels, so the result
// is the size of the multiset difference.
//
// The one idea: i points at the smallest name of a1 not yet looked at and j at the smallest of a2.
// If a1[i] is smaller than a2[j], a1[i] cannot be in a2 (everything left in a2 is at least a2[j]),
// so it is in exactly one list: count it and move i. The same for a2[j] smaller. Equal fronts
// are in both: skip both. When one list runs out, every name left in the other is in one list only.
//
// Time: O(n + m) -- each index only moves right.
// Space: O(1) -- two indices and the count.

public final class NonCrooks {

  public static int nonCrooks(int[] a1, int[] a2) {
    int n = a1.length;
    int m = a2.length;
    int count = 0;
    int i = 0;
    int j = 0;

    while (i < n && j < m) {
      if (a1[i] < a2[j]) { // COUNT: a1[i] is in a1 only
        i++;
        count++;
      } else if (a1[i] == a2[j]) { // SKIP: in both lists
        i++;
        j++;
      } else if (a2[j] < a1[i]) { // COUNT: a2[j] is in a2 only
        j++;
        count++;
      }
    }
    count += a1.length - i; // COUNT what is left of a1: none of it is in a2
    count += a2.length - j; // COUNT what is left of a2
    return count;
  }

  public static void main(String[] args) {
    int[] ar1 = { 1, 5, 10, 20, 40, 80 };
    int[] ar2 = { 6, 7, 20, 80, 100 };
    System.out.println(nonCrooks(ar1, ar2)); // 7

    int[] a3 = { 3, 4, 5, 5, 10 };
    int[] a4 = { 5, 5, 10, 20 };
    System.out.println(nonCrooks(a3, a4)); // 3
  }
}
