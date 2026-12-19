/**
 * LeetCode #1929: Concatenation of Array
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-19T05:44:23.965Z
 */

class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[2*nums.length];
        for(int i=0; i < nums.length; i++){
            ans[i] = nums[i];
            ans[i+nums.length] = nums[i];
        }
    return ans;
    }
}