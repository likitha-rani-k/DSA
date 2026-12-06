/**
 * LeetCode #231: Power of Two
 * Difficulty: Easy
 * Language: Python3
 * Date: 2026-12-06T14:06:09.060Z
 */

class Solution:
    def isPowerOfTwo(self, n: int) -> bool:
        if n == 0:
            return False

        # if a no.is power of 2 it shd be diviisible by 2 so repeated division works until you reach 1 . if we reach 1 by doing repeated division it is considered a power of 2 .
        while n % 2 == 0:
            n = n//2

        return n == 1