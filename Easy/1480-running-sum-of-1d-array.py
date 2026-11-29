/**
 * LeetCode #1480: Running Sum of 1d Array
 * Difficulty: Easy
 * Language: Python3
 * Date: 2026-11-29T16:47:52.972Z
 */

class Solution:
    def runningSum(self, nums: list[int]) -> list[int]:
        for i in range(1,len(nums)):
            nums[i] += nums[i-1]
        return nums
        