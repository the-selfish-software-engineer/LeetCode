class Solution {
    public int minStartValue(int[] nums) {
            int[] prefix = new int[nums.length]; 
        prefix[0] = nums[0];
        int min = prefix[0];
        for(int i=1;i<prefix.length;i++){
            prefix[i] = prefix[i-1] + nums[i];
            min = Math.min(min, prefix[i]);
        }
        int start=1;

        while(min<0){
            min++;
            start++;
        }
        return start;
    }
}