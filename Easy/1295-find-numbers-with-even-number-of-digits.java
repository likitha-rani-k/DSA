/**
 * LeetCode #1295: Find Numbers with Even Number of Digits
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-18T16:34:45.588Z
 */

class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for(int i=0; i<nums.length ; i++){
            if(String.valueOf(nums[i]).length() % 2 == 0){
                count += 1;
            }
        }
    return count;
    }
}