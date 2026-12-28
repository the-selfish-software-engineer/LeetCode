class Solution {
    public void reverseString(char[] s) {
        int size = s.length-1;
        int left=0;
        int right = size-left;
        while(left < right){
            char tmp = s[right];
            s[right--] = s[left];
            s[left++] = tmp; 

        }
        System.out.println(s);
    }
}