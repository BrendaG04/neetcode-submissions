class Solution {
    public boolean isAnagram(String s, String t) {
        // 1. If the lengths of the strings are NOT the same, 
        //    they can’t be anagrams.
        if (s.length() != t.length()) {
            return false;
        }

        // 2. Create an array of 26 elements (one for each lowercase letter).
        //    This will keep track of character counts.
        int count[] = new int[26];

        // 3. Loop over the strings character by character.
        for (int i = 0; i < s.length(); i++) {
            // Increment the count for character in 's'.
            // Subtract the count for character in 't'.
            // This way, matching characters cancel each other out.
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--; 
        }

        // 4. After processing both strings, if it's an anagram,
        //    every count must be 0.
        for (int val : count) {
            if (val != 0) {
                // Means there's a character with a mismatched count.
                return false;
            }
        }

        // 5. If we get here, all counts matched perfectly. It's an anagram.
        return true;
    }
}