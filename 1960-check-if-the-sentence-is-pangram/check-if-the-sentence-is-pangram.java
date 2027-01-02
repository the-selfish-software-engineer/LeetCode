class Solution {
    public boolean checkIfPangram(String sentence) {
        int alphabetSize = 26;
        if(sentence.length() < alphabetSize) return false;
        
      Set<Character> pangram = new HashSet<>();
        for(char letter:sentence.toCharArray()){
            pangram.add(letter);
        }
        return pangram.size() ==26;
    }
}