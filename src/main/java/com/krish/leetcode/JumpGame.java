package com.krish.leetcode;

/**
 * Solution for the Jump Game problem.
 * <a href="https://leetcode.com/problems/jump-game/description/">55. Jump Game
 * | LeetCode</a>
 * <p>
 * <strong>First Thought:</strong>
 * A greedy approach is ideal because we only need to track the furthest
 * reachable index at any point
 * to determine if the end of the array is accessible.
 *
 * <p>
 * <strong>Approach:</strong>
 * 1. Initialize a variable {@code reachable} to 0, representing the maximum
 * index we can reach.
 * 2. Iterate through the array using index {@code i}:
 * - If {@code i} is greater than {@code reachable}, it means the current index
 * is unreachable from any previous position, so return {@code false}.
 * - Update {@code reachable} to the maximum of its current value and the
 * furthest reach from the current index:
 * {@code Math.max(reachable, i + nums[i])}.
 * - If {@code reachable} is greater than or equal to the last index of the
 * array, return {@code true} immediately.
 * 3. If the loop completes, return {@code true}.
 *
 * <p>
 * <strong>Example:</strong> {@code nums = [2, 3, 1, 0, 4]}
 * <ul>
 * <li>i = 0: {@code nums[0] = 2}. {@code reachable = max(0, 0 + 2) = 2}.</li>
 * <li>i = 1: {@code nums[1] = 3}. {@code reachable = max(2, 1 + 3) = 4}.</li>
 * <li>Since {@code reachable >= 4} (last index), return {@code true}.</li>
 * </ul>
 *
 * <p>
 * <strong>Complexity Analysis:</strong>
 * <ul>
 * <li>Time Complexity: O(n) - We perform a single pass through the input
 * array.</li>
 * <li>Space Complexity: O(1) - We only store a single integer variable for
 * tracking reach.</li>
 * </ul>
 */
public class JumpGame {
    public static void main(String[] args) {
        System.out.println("Can jump last element of [2,3,1,1,4]: " + canJumpToLast(new int[] { 2, 3, 1, 1, 4 }));
        System.out.println("Can jump last element of [2,3,1,3,4]: " + canJumpToLast(new int[] { 2, 3, 1, 3, 4 }));
        System.out.println("Can jump last element of [3,2,1,0,4]: " + canJumpToLast(new int[] { 3, 2, 1, 0, 4 }));
        System.out.println("Can jump last element of [0]: " + canJumpToLast(new int[] { 0 }));
    }

    public static boolean canJumpToLast(int[] nums) {
        if (nums.length == 1)
            return true;
        int reachable = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > reachable)
                return false;
            reachable = Math.max(reachable, i + nums[i]);
            if (reachable >= nums.length - 1)
                return true;
        }
        return true;
    }
}
