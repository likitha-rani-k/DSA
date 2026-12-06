/**
 * LeetCode #326: Power of Three
 * Difficulty: Easy
 * Language: Python3
 * Date: 2026-12-06T14:10:49.055Z
 */

class Solution:
    def isPowerOfThree(self, n: int) -> bool:
        if n == 0:
            return False

        while n % 3 == 0:
            n = n//3

        return n == 1