class Solution {
    public static int[] sortedSquares(int[] nums) {
        int size = nums.length;
        int left = 0;
        int right = size-1;
        int[] result = new int[size];
        for(int i=size-1;i>-1;i--){
            if(Math.abs(nums[left]) < Math.abs(nums[right])){
                result[i]=nums[right]*nums[right];
                right--;
            } else {
                result[i]=nums[left]*nums[left];
                left++;
            }
        }
        return result;
    }
}