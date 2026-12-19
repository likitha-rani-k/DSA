/**
 * LeetCode #1732: Find the Highest Altitude
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-19T09:41:20.503Z
 */

class Solution {
    public int largestAltitude(int[] gain) {
        int[] alt = new int[gain.length + 1];
        alt[0] = 0;
        int highest = 0;
        for(int i=1; i<alt.length; i++){
            alt[i] = alt[i-1] + gain[i-1];
        }
        for(int i=0; i<alt.length; i++){
            if(alt[i] > highest){
                highest = alt[i];
            }
        }
    return highest;
    }
}