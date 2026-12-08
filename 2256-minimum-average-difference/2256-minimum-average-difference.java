class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        
        // Calculate total sum using long to prevent integer overflow
        for (int num : nums) {
            totalSum += num;
        }
        
        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int minIndex = 0;
        
        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            long suffixSum = totalSum - prefixSum;
            
            long leftAvg = prefixSum / (i + 1);
            // Guard against division by zero on the last element
            long rightAvg = (i == n - 1) ? 0 : suffixSum / (n - 1 - i);
            
            long currentDiff = Math.abs(leftAvg - rightAvg);
            
            // Strictly less (<) ensures we keep the smallest index on ties
            if (currentDiff < minDiff) {
                minDiff = currentDiff;
                minIndex = i;
            }
        }
        
        return minIndex;
    }
}
