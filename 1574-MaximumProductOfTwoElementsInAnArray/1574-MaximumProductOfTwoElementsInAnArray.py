# Last updated: 11/30/2026, 7:10:24 PM
class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        max1 = 1
        max2 = 2
        for num in nums:
            if num > max1:
                max2 = max1
                max1 = num
            elif num > max2:
                max2 = num
        
        return (max1 - 1) * (max2 -1)