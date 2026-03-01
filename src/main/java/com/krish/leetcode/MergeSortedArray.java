package com.krish.leetcode;

import java.util.Arrays;

/**
 * <pre>
 * <a href=
 * "https://leetcode.com/problems/merge-sorted-array/description/?envType=study-plan-v2&envId=top-interview-150">88.
 * Merge Sorted Array | Top Interview 150</a>
 *
 * <b>Title:</b> Merge Sorted Array
 *
 * <b>Difficulty:</b> Easy
 *
 * <b>Tags:</b> Array, Two Pointers, Sorting
 *
 * <b>Company Tags:</b> Google, Amazon, Facebook, Microsoft
 *
 * <b>Problem Statement:</b>
 * You are given two integer arrays num1 and num2, sorted in non-decreasing
 * order,
 * and two integers m and n, representing the number of valid elements in num1
 * and num2 respectively.
 * Merge num2 into num1 as one sorted array. The final sorted array should not
 * be returned by the function,
 * but instead be stored inside the array num1. To accommodate this, num1 has a
 * length of m + n,
 * where the last n elements are set to 0 and should be ignored. num2 has a
 * length of n.
 *
 * <b>Approach:</b>
 * Two-Pointer Backward Pass - Start from the end of both arrays and compare
 * elements.
 * Place the larger element at the end of num1 and move the corresponding
 * pointer backward.
 * This avoids overwriting elements in num1 that haven't been processed yet.
 * Time: O(m + n), Space: O(1)
 *
 * <b>Complexity Analysis:</b>
 * Time Complexity: O(m + n) - single pass through both arrays
 * Space Complexity: O(1) - in-place merge, no extra space needed
 *
 * <b>Example:</b>
 * Input: num1 = [1,2,3,0,0,0], m = 3, num2 = [2,5,6], n = 3
 * Output: [1,2,2,3,5,6]
 */
public class MergeSortedArray {

    public static void merge(int[] num1, int m, int[] num2, int n) {
        int i = m - 1; // pointer for num1's original elements
        int j = n - 1; // pointer for num2
        int k = m + n - 1; // pointer for num1's end position

        // Compare elements from the end and place the larger one at position k
        while (i >= 0 && j >= 0) {
            if (num1[i] >= num2[j]) {
                num1[k] = num1[i];
                i--;
            } else if (num1[i] < num2[j]) {
                num1[k] = num2[j];
                j--;
            }
            k--;
        }

        // Copy remaining num2 elements if any
        while (j >= 0) {
            num1[k] = num2[j];
            j--;
            k--;
        }
    }

    public static void main(String[] args) {
        int[] num1 = new int[] { 1, 2, 3, 0, 0, 0 };
        int[] num2 = new int[] { 2, 5, 6 };

        merge(num1, num1.length - num2.length, num2, num2.length);
        Arrays.stream(num1).forEach(i -> System.out.print(i + " "));
    }
}
