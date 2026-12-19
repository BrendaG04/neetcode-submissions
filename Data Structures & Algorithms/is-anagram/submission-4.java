class Solution {
    public boolean isAnagram(String s, String t) {

        //hashmap
        if (s.length() != t.length()){
            return false;
        }

        //Two hasmaps to store chracter frequencies
        HashMap<Character , Integer> countS = new HashMap<>();
        HashMap<Character , Integer> countT = new HashMap<>();

        //looping through the string letters
        for (int i =0 ; i <s.length(); i++){
            //Stores the current character from both strings
            char charS = s.charAt(i);
            char charT = t.charAt(i);

            //updates hash maps (updates character frequency)
            countS.put(charS, countS.getOrDefault(s.charAt(i),0) +1);
            countT.put(charT, countT.getOrDefault(t.charAt(i),0) +1);
        } 
        //true if both strings have same frequency for same characters
        return countS.equals(countT);
    }
}
