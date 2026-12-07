/**
 * LeetCode #912: Sort an Array
 * Difficulty: Medium
 * Language: Python3
 * Date: 2026-12-07T13:45:38.135Z
 */

class Solution:
    def sortArray(self, nums: list[int]) -> list[int]:
        n = len(nums)

        for i in range(n):

            for j in range (n-i-1):
                if nums[j] > nums[j+1]:
                    nums[j],nums[j+1] = nums[j+1],nums[j]

        return nums
