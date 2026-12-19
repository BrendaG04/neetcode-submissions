class Solution {
    public boolean isAnagram(String s, String t) {

        ////if s and t are anagrams return true
        //both have same characters same lenght

        if (s.length() != t.length()){
            return false;
        }

        ///Convert these strings into arrays of chacracters
        char [] sChars= s.toCharArray();
        char [] tChars= t.toCharArray();

        //Sort each array of characters
        Arrays.sort(sChars);
        Arrays.sort(tChars);

        //comapre
        return Arrays.equals(sChars,tChars);

    }
}
