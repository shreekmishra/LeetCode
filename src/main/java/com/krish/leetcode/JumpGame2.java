package com.krish.leetcode;

/**
 * <a href="https://leetcode.com/problems/jump-game-ii/description/">45. Jump
 * Game II</a>
 *
 * <p>
 * <h3>Problem Statement:</h3><br>
 * You are given a 0-indexed array of integers nums of length n. You are
 * initially positioned at index 0. Each element nums[i] represents the maximum
 * length of a forward jump from index i. Return the minimum number of jumps to
 * reach index n - 1. It is guaranteed that you can reach index n - 1.
 *
 * <p>
 * <h3>First Thought:</h3>
 * A BFS-like approach where each "level" represents one jump. At each level,
 * we explore all positions reachable from the current range and track the
 * farthest position we can reach for the next level.
 *
 * <p>
 * <h3>Approach:</h3>
 * Greedy (BFS-Level) — Maintain two pointers:
 * <ol>
 * <li>{@code currentEnd}: the farthest index reachable with the current
 * number of jumps (end of the current BFS level).</li>
 * <li>{@code farthest}: the farthest index reachable from any position
 * within the current level.</li>
 * </ol>
 * Iterate through the array (up to the second-to-last index). At each position,
 * update {@code farthest}. When {@code i} reaches {@code currentEnd}, a jump is
 * required — increment the counter and set {@code currentEnd = farthest}.
 *
 * <p>
 * <h4>Example:</h4>
 * Let's trace through {@code nums = [2, 3, 1, 1, 4]} step by step:
 * <p>
 * <b>Initial State</b> <br>
 * 
 * <pre>{@code 
 * nums =  [2, 3, 1, 1, 4]
 * index =  0  1  2  3  4
 * jumps = 0,  currentEnd = 0,  farthest = 0
 * }</pre>
 * 
 * <b>Iteration {@code i = 0}</b>
 * 
 * <pre>{@code 
 * farthest = max(0, 0 + nums[0]) = max(0, 2) = 2
 * i == currentEnd? → 0 == 0 ✅  →  jump!
 *     jumps = 1
 *     currentEnd = 2
 * State: jumps = 1, currentEnd = 2, farthest = 2
 * }
 * 🟢 Jump 1: From index 0, we can reach up to index 2. We've consumed level 0, so we must jump.
 * </pre>
 * 
 * <b>Iteration {@code i = 1}</b>
 * 
 * <pre>{@code 
 * farthest = max(2, 1 + nums[1]) = max(2, 4) = 4
 * i == currentEnd? → 1 == 2 ❌  →  no jump yet
 * State: jumps = 1, currentEnd = 2, farthest = 4
 * }
 * 🔵 Still inside jump 1's range (indices 1–2). From index 1, we could reach index 4. We note this but don't jump yet.
 * </pre>
 * 
 * <b>Iteration {@code i = 2}</b>
 * 
 * <pre>{@code 
 * farthest = max(4, 2 + nums[2]) = max(4, 3) = 4
 * i == currentEnd? → 2 == 2 ✅  →  jump!
 *     jumps = 2
 *     currentEnd = 4
 * State: jumps = 2, currentEnd = 4, farthest = 4
 * }
 * 🟢 Jump 2: We've exhausted level 1's range. The farthest we can reach from this level is index 4 — which is the last index!
 * </pre>
 * 
 * <b>Iteration {@code i = 3}</b>
 * 
 * <pre>{@code 
 * Loop condition: i < nums.length - 1  →  3 < 4 ✅
 * farthest = max(4, 3 + nums[3]) = max(4, 4) = 4
 * i == currentEnd? → 3 == 4 ❌  →  no jump
 * State: jumps = 2, currentEnd = 4, farthest = 4
 * }
 * 🔵 Still inside jump 2's range. No additional jump needed.
 * </pre>
 * 
 * Loop ends ({@code i = 4} fails {@code i < nums.length - 1}) <br>
 * ✅ Result: 2 jumps (index 0 → 1 → 4) <br>
 * 
 * <b>Visual Summary</b>
 * 
 * <pre>{@code 
 * Index:    0    1    2    3    4
 * Value:   [2]  [3]  [1]  [1]  [4]
 *           ├────────┤              ← Jump 1 lands anywhere in [1..2]
 *                ├─────────────┤    ← From index 1, reach extends to 4
 *                                   ← Jump 2 lands at index 4 ✅
 * 
 * Level 0:  [0]                     → currentEnd = 0, jump! → currentEnd = 2
 * Level 1:       [1, 2]             → currentEnd = 2, jump! → currentEnd = 4
 * Level 2:              [3, 4]      → index 4 is the destination 🎯
 * }
 * </pre>
 * 
 * <p>
 * The key insight is that we only count a jump when we've explored every
 * position in the current level ({@code i == currentEnd}), picking the best
 * possible next landing zone. This guarantees the minimum number of jumps.
 * 
 * <p>
 * <strong>Complexity Analysis:</strong>
 * <ul>
 * <li>Time Complexity: O(n) — single pass through the array.</li>
 * <li>Space Complexity: O(1) — only a few integer variables.</li>
 * </ul>
 */
public class JumpGame2 {
    public static void main(String[] args) {
        System.out.println("Jump Count for [2,3,1,1,4]: " + jump(new int[] { 2, 3, 1, 1, 4 }));
        System.out.println("Jump Count for [2,3,0,1,4]: " + jump(new int[] { 2, 3, 0, 1, 4 }));
        System.out.println("Jump Count for [1,2]: " + jump(new int[] { 1, 2 }));
        System.out.println("Jump Count for [7,0,9,6,9,6,1,7,9,0,1,2,9,0,3]: "
                + jump(new int[] { 7, 0, 9, 6, 9, 6, 1, 7, 9, 0, 1, 2, 9, 0, 3 }));
    }

    public static int jump(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }
}
