/**
 * LeetCode #75: Sort Colors
 * Difficulty: Medium
 * Language: Python3
 * Date: 2026-12-07T13:50:27.336Z
 */

class Solution:
    def sortColors(self, nums: list[int]) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        
        n = len(nums)

        for i in range(n):
            for j in range(n-i-1):
                if nums[j] > nums[j+1]:
                    nums[j],nums[j+1] = nums[j+1],nums[j]
