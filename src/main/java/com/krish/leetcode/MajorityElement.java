package com.krish.leetcode;

import java.util.HashMap;
import java.util.Map;

/**
 * <pre>
 * <a href="https://leetcode.com/problems/majority-element/description/">169.
 * Majority Element | LeetCode</a>
 *
 * <b>Title:</b> Majority Element
 *
 * <b>Difficulty:</b> Easy
 *
 * <b>Tags:</b> Array, Hash Table, Divide and Conquer, Sorting, Bit Manipulation
 *
 * <b>Company Tags:</b> Google, Facebook, Microsoft, Amazon, Apple, Adobe, Uber,
 * Bloomberg, Oracle, Yahoo, eBay, LinkedIn, PayPal, Yelp, Twitter, Dropbox,
 * Airbnb,
 * Pinterest, Stripe, Intuit, Salesforce, VMware, Cisco, Intel, Qualcomm, AMD,
 * NVIDIA,
 * Micron, Texas Instruments, Broadcom, Analog Devices, Maxim Integrated,
 * Microchip
 * Technology, STMicroelectronics, Infineon Technologies, NXP Semiconductors,
 * Renesas
 * Electronics, ON Semiconductor, Cypress Semiconductor, Microsemi, Silicon
 * Labs, Dialog
 * Semiconductor, ams-OSRAM, Infineon Technologies, NXP Semiconductors, Renesas
 * Electronics, ON Semiconductor, Cypress Semiconductor, Microsemi, Silicon
 * Labs, Dialog
 * Semiconductor, ams-OSRAM
 * 
 * 
 *
 * <b>Problem Statement:</b>
 * Given an array nums of size n, return the majority element.
 * The majority element is the element that appears more than ⌊n / 2⌋ times.
 * You may assume that the majority element always exists in the array.
 *
 * <b>Approach:</b>
 * Boyer-Moore Voting Algorithm - Initialize a candidate and a counter. Iterate
 * through the array, incrementing the counter when the current element matches
 * the candidate and decrementing otherwise. If the counter reaches 0, update
 * the candidate to the current element. The final candidate will be the
 * majority
 * element.
 * Time: O(n), Space: O(1)
 *
 * <b>Complexity Analysis:</b>
 * Time Complexity: O(n) - single pass through the array
 * Space Complexity: O(1) - constant extra space
 *
 * <b>Example:</b>
 * Input: nums = [3,2,3]
 * Output: 3
 *
 * Input: nums = [2,2,1,1,1,2,2]
 * Output: 2
 */
public class MajorityElement {
    public static void main(String[] args) {
        int[] nums = new int[] { 2, 2, 1, 1, 1, 2, 2, 1, 1 };
        int majorityElement = findMajorityElement2(nums);
        System.out.println("Majority Element: " + majorityElement);

    }

    /**
     * <b>Approach:</b>
     * Sorting - Sort the array and return the element at the middle index (n/2).
     * Since the majority element appears more than n/2 times, it will always
     * occupy the middle position in a sorted array.
     *
     * <b>Complexity Analysis:</b>
     * Time Complexity: O(n log n) - due to sorting the array
     * Space Complexity: O(1) or O(n) - depending on the sorting algorithm used
     *
     * <b>Example:</b>
     * Input: nums = [2,2,1,1,1,2,2]
     * Sorted: [1,1,1,2,2,2,2]
     * Middle element: nums[7/2] = nums[3] = 2
     */
    private static int findMajorityElement(int[] nums) {
        if (nums.length == 1)
            return nums[0];
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums) {
            int count = countMap.getOrDefault(num, 0) + 1;
            countMap.put(num, count);
            if (count > nums.length / 2)
                return num;
        }
        return nums[0];
    }

    /**
     * <b>Approach:</b>
     * Boyer-Moore Voting Algorithm - Initialize a candidate and a counter. Iterate
     * through the array, incrementing the counter when the current element matches
     * the candidate and decrementing otherwise. If the counter reaches 0, update
     * the candidate to the current element. The final candidate will be the
     * majority
     * element.
     * Time: O(n), Space: O(1)
     *
     * <b>Complexity Analysis:</b>
     * Time Complexity: O(n) - single pass through the array
     * Space Complexity: O(1) - constant extra space
     *
     * <b>Example:</b>
     * Input: nums = [2,2,1,1,1,2,2]
     * Output: 2
     */
    private static int findMajorityElement2(int[] nums) {
        int candidate = nums[0];
        int count = 1;
        // Find potential candidate
        for (int i = 1; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
            }
            if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
            System.out.println(candidate + " " + nums[i] + " " + count);
        }
        return candidate;
    }
}
