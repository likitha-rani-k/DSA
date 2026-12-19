/**
 * LeetCode #1389: Create Target Array in the Given Order
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-19T06:55:05.885Z
 */

class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<index.length; i++){
            list.add(index[i] , nums[i]);
        }
        int[] target = new int[nums.length];
        for(int i=0; i<nums.length; i++){
            target[i] = list.get(i); 
        }
    return target;
    }
}