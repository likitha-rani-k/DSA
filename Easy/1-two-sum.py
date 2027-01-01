/**
 * LeetCode #1: Two Sum
 * Difficulty: Easy
 * Language: Python3
 * Date: 2027-01-01T09:08:50.494Z
 */

class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        seen = {}
        
        for i, num in enumerate(nums):
            complement = target - num
            
            if complement in seen:
                return [seen[complement], i]
                
            seen[num] = i
