# Last updated: 11/30/2026, 7:10:21 PM
class Solution:
    def maxDepth(self, s: str) -> int:
        globalMax = 0
        currMax = 0
        for i in range(len(s)):
            if(s[i] == '('):
                currMax=currMax+1
            elif(s[i] == ')'):
                currMax = currMax - 1
            globalMax = max(currMax, globalMax)
        return globalMax