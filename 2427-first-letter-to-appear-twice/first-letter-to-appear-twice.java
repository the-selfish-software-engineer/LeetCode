class Solution {
    public char repeatedCharacter(String s) {
        int length  = s.length();
        boolean[] letters = new boolean[127];
        for(int i=0;i<length;i++){
            char letter = s.charAt(i);
            if(letters[letter]) return letter;
            letters[letter] = true;
        }
        return '\0';
    }
}