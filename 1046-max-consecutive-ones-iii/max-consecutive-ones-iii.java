class Solution {
    public int longestOnes(int[] nums, int k) {
         int maxSize = 0;
        int flips = 0;
        int left = 0;
        for(int right=0;right<nums.length;right++){

            if(nums[right] == 0) flips++;

            while(flips > k){
                if(nums[left] == 0) flips--;
                left++;
            }
            
            maxSize = Math.max(maxSize, right-left+1);
            
        }
        return maxSize;
        
    }
}