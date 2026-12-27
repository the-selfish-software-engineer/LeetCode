class Solution {
    public int lengthOfLongestSubstring(String s) {
        int curr = 0;
        int left = 0;
        char[] chars = s.toCharArray();
        boolean[] lookup = new boolean[127];
        for(int right = 0;right<chars.length;right++){
            char newChar = chars[right];

            while(lookup[newChar]){
                char leavingChar = chars[left];
                lookup[leavingChar] = false;
                left++;
            }
            lookup[newChar] = true;
            curr = Math.max(curr, right - left +1);
        }
        return curr;
        
    }
}