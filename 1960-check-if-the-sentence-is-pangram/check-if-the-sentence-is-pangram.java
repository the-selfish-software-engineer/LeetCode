class Solution {
    public boolean checkIfPangram(String sentence) {
      Set<Character> pangram = new HashSet<>();
        for(char letter:sentence.toCharArray()){
            pangram.add(letter);
        }
        return pangram.size() ==26;
    }
}