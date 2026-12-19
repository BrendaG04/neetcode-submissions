class Solution {
    public String mergeAlternately(String word1, String word2) {
        
        int l = 0 ;
        int r = 0 ;
        StringBuilder s = new StringBuilder();

        while (l < word1.length() || r < word2.length()){
            if (l < word1.length()) {
                s.append(word1.charAt(l));
                l++;
            }
            if (r < word2.length()) {
                s.append(word2.charAt(r));
                r++;
            }
        }

        return s.toString();

    }
}