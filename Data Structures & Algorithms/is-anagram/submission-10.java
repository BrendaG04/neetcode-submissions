class Solution {
    public boolean isAnagram(String s, String t) {

        char[] sCA = s.toCharArray();
        char[] tCA = t.toCharArray();

        Arrays.sort(sCA);
        Arrays.sort(tCA);

        return Arrays.equals(sCA, tCA);
    }
}
