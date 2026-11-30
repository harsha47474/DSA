# Last updated: 11/30/2026, 7:13:16 PM
class Solution:
    def minSubArrayLen(self, target: int, nums: List[int]) -> int:
        n = len(nums)
        left = 0
        sum = 0
        min_length = n+1
        for right in range(0, n):
            sum += nums[right]
            while left<=right and sum >= target:
                min_length = min(min_length, right - left + 1)
                sum -= nums[left]
                left+=1
        
        return 0 if min_length == n+1 else min_length
