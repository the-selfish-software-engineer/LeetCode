class Solution {
    public int waysToSplitArray(int[] nums) {
        long[] prefix = new long[nums.length];
        prefix[0] = nums[0];
        for(int i=1;i<nums.length;i++) prefix[i] = prefix[i-1] + nums[i];

    
        int validSplits = 0;
        for(int i = 0;i<prefix.length-1;i++){
            long left_section = prefix[i];
            long right_section = (prefix[prefix.length-1] - left_section);
            if( left_section >= right_section ) validSplits++;
        }
        return validSplits;
    }
}