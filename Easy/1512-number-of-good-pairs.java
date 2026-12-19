/**
 * LeetCode #1512: Number of Good Pairs
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-19T09:03:59.459Z
 */

class Solution {
    public int numIdenticalPairs(int[] nums) {
        int good = 0;
        for(int i=0; i<nums.length; i++){
            for(int j= i+1; j<nums.length; j++){
                if(nums[i] == nums[j]){
                    good++;
                }
            }
        }
    return good;
    }
}