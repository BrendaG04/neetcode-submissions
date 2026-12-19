class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> window = new HashMap<>();

        int l = 0 ;
        int res = 0;

        for (int r = 0 ; r < s.length() ; r++){
            if (window.containsKey(s.charAt(r))){
                l = Math.max(l, window.get(s.charAt(r)) + 1);
            }
            window.put(s.charAt(r), r);
            res = Math.max(res, r - l + 1);
        }   
        return res; 

    }
}
