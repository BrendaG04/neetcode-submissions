class Solution {
    public boolean isPalindrome(String s) {
        
        //two pointers
        int l = 0 ;
        int r = s.length()-1;

        //traverse the pointers till they meet
        while (l < r){
            //moves left while its not a alphanumeric
            while( l < r && !Character.isLetterOrDigit(s.charAt(l))){
                l++;
            }
            //moves right while its not a alphanumeric
            while( l < r && !Character.isLetterOrDigit(s.charAt(r))){
                r--;
            }

            //comapres characters(sensitive case) if not the same returns false not a palindrome
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))){
                return false; 
            }
            l++;
            r--;
        }
        return true; 
    }
}
