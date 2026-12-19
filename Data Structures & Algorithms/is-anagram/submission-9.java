class Solution {
    public boolean isAnagram(String s, String t) {

        //create array of characters
        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();

        //sort the arrays
        Arrays.sort(sChars);
        Arrays.sort(tChars);

        return Arrays.equals(sChars, tChars);

    }
}
