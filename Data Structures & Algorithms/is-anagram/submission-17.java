class Solution {
    public boolean isAnagram(String s, String t) {

        char [] sA = s.toCharArray();
        char [] sT = t.toCharArray();

        Arrays.sort(sA);
        Arrays.sort(sT);

        return Arrays.equals(sA,sT); 
    }
}
