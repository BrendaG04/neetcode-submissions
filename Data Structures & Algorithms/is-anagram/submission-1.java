class Solution {
    public boolean isAnagram(String s, String t) {

        //O(nlogn = m logm)
        //O(1) or O(n+m)
        //Problem: return true - s & t contain same characters (anagram)
        //         return false - s & t dont match characters
        //has to be same length

        if (s.length() != t.length()){
            return false; 
        }
        //turn strings into array of chars
        char [] tArray = t.toCharArray();
        char [] sArray = s.toCharArray();

        //sort the chars alphabetically
        Arrays.sort(tArray);
        Arrays.sort(sArray);

        //true if both match
        return Arrays.equals(tArray , sArray);   
    }
}
