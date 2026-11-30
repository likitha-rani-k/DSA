/**
 * LeetCode #2: Add Two Numbers
 * Difficulty: Medium
 * Language: Python3
 * Date: 2026-11-30T16:55:18.090Z
 */

class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        seen = {}
        
        for i, num in enumerate(nums):
            complement = target - num
            
            if complement in seen:
                return [seen[complement], i]
                
            seen[num] = i
