/**
 * LeetCode #238: Product of Array Except Self
 * Difficulty: Medium
 * Language: Java
 * Date: 2026-12-20T10:09:53.412Z
 */

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        // Pass 1: Calculate product of all elements to the LEFT of i
        int left = 1;
        for (int i = 0; i < n; i++) {
            ans[i] = left;
            left = left * nums[i];
        }

        // Pass 2: Multiply by product of all elements to the RIGHT of i
        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            ans[i] = ans[i] * right;
            right = right * nums[i];
        }

        return ans;
    }
}
