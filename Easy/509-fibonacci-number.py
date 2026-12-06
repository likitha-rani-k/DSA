/**
 * LeetCode #509: Fibonacci Number
 * Difficulty: Easy
 * Language: Python3
 * Date: 2026-12-06T13:49:00.795Z
 */

class Solution:
    def fib(self, n: int) -> int:
        if n == 0 or n ==1 :
            return n
        return self.fib(n-1) + self.fib(n-2)