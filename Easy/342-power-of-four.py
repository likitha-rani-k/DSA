/**
 * LeetCode #342: Power of Four
 * Difficulty: Easy
 * Language: Python3
 * Date: 2026-12-06T14:14:25.938Z
 */

class Solution:
    def isPowerOfFour(self, n: int) -> bool:
        if n==0:
            return False

        while n % 4 == 0 or n%2==0:
            n = n//2

        return n == 1