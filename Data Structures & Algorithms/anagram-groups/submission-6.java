class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        //For each string, we will map each anagram string into an arraylist
        Map<String, List<String>> res = new HashMap<>();

        //for every string
        for (String s : strs){
            //keep track of anagrams
            int [] count = new int [26];
            //for evey character in a string
            //maps each character to an index 
            for (char c : s.toCharArray()){
                //holds the frequency of each character in the string.
                count[c - 'a']++;
            }
            //turns the frequency array into a string like "[1, 0, 0, 0, 1, 0, ..., 1]".
            //This stringified array becomes the key in the map.
            String key = Arrays.toString(count);
            //If the key doesn’t exist, create a new empty list for that key.
            res.putIfAbsent(key, new ArrayList<>());
            //Add the current string into the correct list (its anagram group).
            res.get(key).add(s);
        } 
        //??
        return new ArrayList<>(res.values());
    }
}
