/**
 * LeetCode #231: Power of Two
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-18T16:05:58.284Z
 */

class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n == 0){
            return false;
        }

        while(n%2 == 0){
            n = n/2;
        }
    return n == 1;
    }
}