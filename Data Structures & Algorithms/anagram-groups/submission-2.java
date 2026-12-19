class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        //Output any order
        //group all anamagrams together into smaller lists (same characters, different order)

        //if empty return empty string 

        //Use an approach to kepe track of the occurence of each character to match anagarams (list of count)
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            int [] count = new int [26];
            //Convert the string to a character array and loop through it.
            //For each character c, find its index in the count array by subtracting 'a', then increment that index. This populates the frequency count.
            for (char c : s.toCharArray()){
                count[c - 'a']++;
            }
            //Convert the character count array to a string so it can be used as a key in the map.
            String key = Arrays.toString(count);
            //If this key doesn’t exist in the map yet, add it with a new empty list.
            map.putIfAbsent(key, new ArrayList<>());
            //Add the current string to the list that corresponds to its anagram key
            map.get(key).add(s);
        }
        //After processing all strings, return all the grouped anagram lists.
        return new ArrayList<>(map.values());
    }
}
