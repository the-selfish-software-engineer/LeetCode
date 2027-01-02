class Solution {
    public int missingNumber(int[] nums) {
        int expected=0;
        for(int i=1;i<nums.length+1;i++)
            expected+=i;
        
        int real=0;
        for(int i=0;i<nums.length;i++)
            real+=nums[i];

        return expected-real;
        
    }
}