package com.krish.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/h-index/description/">274. H-Index</a>
 *
 * <p>
 * <h3>Problem Statement:</h3>
 * Given an array of integers {@code citations} where {@code citations[i]} is
 * the number of citations a researcher received for their ith paper, return
 * the researcher's h-index. The h-index is the maximum value of {@code h} such
 * that the researcher has published at least {@code h} papers that have each
 * been cited at least {@code h} times.
 *
 * <p>
 * <h3>First Thought:</h3>
 * The h-index asks: "what is the largest {@code h} such that at least {@code h}
 * papers have &ge; {@code h} citations?" If we sort the citations, position
 * gives us a natural count &mdash; in a sorted array, from any index {@code i}
 * to the end there are exactly {@code n - i} papers, and all of them have
 * &ge; {@code citations[i]} citations. So we just need to find the first
 * position where {@code citations[i] >= n - i}, and that gives us
 * {@code h = n - i}.
 *
 * <p>
 * <h3>Approach 1 &mdash; Sorting (used in {@code hIndex}):</h3>
 * <ol>
 * <li>Sort the array in ascending order.</li>
 * <li>Iterate from the end: at position {@code i}, there are {@code n - i}
 * papers with &ge; {@code citations[i]} citations. If
 * {@code citations[i] >= n - i}, then {@code h = n - i} is a valid
 * h-index. Return the first (largest) such value.</li>
 * </ol>
 * <ul>
 * <li>Time Complexity: O(n log n) &mdash; due to sorting.</li>
 * <li>Space Complexity: O(1) &mdash; in-place sort.</li>
 * </ul>
 *
 * <p>
 * <h3>Approach 2 &mdash; Counting Sort (used in {@code hIndexOptimal}):</h3>
 * <ol>
 * <li>Create a bucket array of size {@code n + 1}. For each citation,
 * increment {@code bucket[min(citation, n)]} (papers with &ge; n
 * citations all go in bucket n).</li>
 * <li>Walk backwards from {@code n}, accumulating paper counts. The first
 * index where the running total &ge; index is the h-index.</li>
 * </ol>
 * <ul>
 * <li>Time Complexity: O(n) &mdash; single pass to fill buckets + single
 * pass to scan.</li>
 * <li>Space Complexity: O(n) &mdash; for the bucket array.</li>
 * </ul>
 *
 * <p>
 * <h3>Example:</h3>
 * {@code citations = [3, 0, 6, 1, 5]}
 *
 * <p>
 * <b>Sorting approach</b> (ascending): {@code [0, 1, 3, 5, 6]}
 * <ul>
 * <li>i=0: n-i=5, citations[0]=0 &rarr; 0 &lt; 5 &rarr; no</li>
 * <li>i=1: n-i=4, citations[1]=1 &rarr; 1 &lt; 4 &rarr; no</li>
 * <li>i=2: n-i=3, citations[2]=3 &rarr; 3 &ge; 3 &rarr; <b>h = 3</b>
 * &#x2705;</li>
 * </ul>
 *
 * <p>
 * <b>Counting sort approach</b>: buckets = {@code [1, 1, 0, 1, 0, 2]}
 * <ul>
 * <li>h=5: total=2 &rarr; 2 &lt; 5 &rarr; no</li>
 * <li>h=4: total=2 &rarr; 2 &lt; 4 &rarr; no</li>
 * <li>h=3: total=3 &rarr; 3 &ge; 3 &rarr; <b>h = 3</b> &#x2705;</li>
 * </ul>
 */
public class HIndex {
    public static void main(String[] args) {
        System.out.println("H-Index for [3,0,6,1,5]: " + hIndex(new int[] { 3, 0, 6, 1, 5 }));
        System.out.println("H-Index for [1,3,1]: " + hIndex(new int[] { 1, 3, 1 }));
        System.out.println("H-Index for [1]: " + hIndex(new int[] { 1 }));
        System.out.println("H-Index for [0]: " + hIndex(new int[] { 0 }));

        System.out.println("\n--- Optimal O(n) ---");
        System.out.println("H-Index for [3,0,6,1,5]: " + hIndexOptimal(new int[] { 3, 0, 6, 1, 5 }));
        System.out.println("H-Index for [1,3,1]: " + hIndexOptimal(new int[] { 1, 3, 1 }));
        System.out.println("H-Index for [1]: " + hIndexOptimal(new int[] { 1 }));
        System.out.println("H-Index for [0]: " + hIndexOptimal(new int[] { 0 }));
    }

    /**
     * Sorting approach — O(n log n) time, O(1) space.
     */
    public static int hIndex(int[] citations) {
        Arrays.sort(citations);
        int n = citations.length;
        for (int i = 0; i < n; i++) {
            if (citations[i] >= n - i) {
                return n - i;
            }
        }
        return 0;
    }

    /**
     * Counting sort approach — O(n) time, O(n) space.
     */
    public static int hIndexOptimal(int[] citations) {
        int n = citations.length;
        int[] buckets = new int[n + 1];

        // Fill buckets: papers with >= n citations all go in bucket[n]
        for (int c : citations) {
            buckets[Math.min(c, n)]++;
        }

        // Walk backwards, accumulating paper count
        int total = 0;
        for (int h = n; h >= 0; h--) {
            total += buckets[h];
            if (total >= h) {
                return h;
            }
        }
        return 0;
    }
}
