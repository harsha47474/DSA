// Last updated: 11/30/2026, 7:12:14 PM
class Solution { 
    public int findMaxConsecutiveOnes(int[] nums) { 
        int count = 0; 
        int n = nums.length; 
        int maxCount = 0; 
        int l = 0; 
        int r = 0; 

        while (r < n) { 
            while (r < n && nums[r] != 1) { 
                r++; 
                l = r; 
                count = 0;
            } 
            
            if (r >= n) break; 

            count++; 
            maxCount = Math.max(count, maxCount); 
            r++; 

            if (r < n && nums[r] == 0) { 
                count = 0; 
            } 
        } 
        return maxCount; 
    } 
}
