class Solution {
    public boolean isPalindrome(String s) {
        //Does it read the same forward and backward?
        //case-insensitive
        //ignore all non alphanumeric

        //one end to the other end
        //two pointer method 
        int l =0 ;
        int r = s.length()-1;

        //traverse till pointers meet
        while ( l < r){
            //Ignore any number that is not a number or letter
            //traver through each character while is not an alphanumeric 
            while (l  < r && !Character.isLetterOrDigit(s.charAt(l))){
                l++;
            }
            while (l < r && !Character.isLetterOrDigit(s.charAt(r))){
                r--;
            }

            //if char is A LETTER OR NUMBER
            //WE will move on to comparing ignoring case
            //if left and right character dont match then return false (cant be palindrome)
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) {
                return false;
            }

            //keep moving on to next char
            //move pointers
            l++;
            r--;
        } return true;
    }
}
