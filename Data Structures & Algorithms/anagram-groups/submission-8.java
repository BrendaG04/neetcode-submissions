class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        //Map - mapping a string to a list
        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : strs){
        //Traverse eact string
            int [] count = new int [26];
            for (char c : s.toCharArray()){
            //traverse each character
                count[c - 'a']++;
            }
            String key = Arrays.toString(count);
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(s);
            //keep track of the freq of character
            //turns this int [] into a string
            //initlaize new arraylist for that string
            //add / atatch the curret string to that key, which is the list
        //return arryalist of these map values
        }
        return new ArrayList<>(map.values());
    }
}
