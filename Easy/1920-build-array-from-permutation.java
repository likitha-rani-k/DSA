/**
 * LeetCode #1920: Build Array from Permutation
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-19T06:25:33.248Z
 */

class Solution {
    public int[] buildArray(int[] nums) {
        int[] ans = new int[nums.length];
        for(int i=0; i<nums.length; i++){
            ans[i] = nums[nums[i]];
        }
    return ans;
    }
}