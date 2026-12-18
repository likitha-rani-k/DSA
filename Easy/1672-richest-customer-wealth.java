/**
 * LeetCode #1672: Richest Customer Wealth
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-18T14:27:10.996Z
 */

class Solution {
    public int maximumWealth(int[][] accounts) {
        int maxWealth = 0;
        for(int i=0 ; i < accounts.length ; i++){
            int currentWealth = 0;
            for(int j=0; j < accounts[i].length; j++){
                currentWealth += accounts[i][j];
            }
            if(currentWealth > maxWealth){
                maxWealth = currentWealth;
            }      
        }
        return maxWealth;
    }
}