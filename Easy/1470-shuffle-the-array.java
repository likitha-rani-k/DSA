/**
 * LeetCode #1470: Shuffle the Array
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-19T06:17:30.495Z
 */

class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[nums.length];
        int index=0;
        for(int i=0; i<(nums.length/2) ; i++){
            ans[index] = nums[i];
            index++;
            ans[index] = nums[i+n];
            index++;
        }
    return ans;
    }
}