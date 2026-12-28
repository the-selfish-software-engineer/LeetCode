class Solution {
    public double findMaxAverage(int[] nums, int k) {
       double maxAvg = 0;
        double sum = 0;
        for(int right = 0;right<k;right++){
            sum += nums[right];
        }
        maxAvg = sum/k;
        for(int right=k;right<nums.length;right++){
            int left = right-k+1;
            sum+=nums[right];
            sum-=nums[left-1];
            maxAvg = Math.max(maxAvg, sum/k);
        }

        return maxAvg;
    }
}