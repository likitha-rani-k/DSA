/**
 * LeetCode #704: Binary Search
 * Difficulty: Easy
 * Language: Python3
 * Date: 2026-12-07T13:32:59.257Z
 */

class Solution:
    def search(self, nums: list[int], target: int) -> int:
        low = 0
        high = len(nums) - 1

        while low <= high:

            mid = (low + high)//2

            if nums[mid] == target:
                return mid

            elif target < nums[mid]:
                high = mid - 1

            elif target > nums[mid]:
                low = mid + 1

        return -1