class Solution {
    public boolean isPalindrome(String s) {
        
        //Palindrome 
        //Reads same forward & backwards
        //Case Insensitive 
        //ignores all non-alphanumeric chars

        //two pointer method 
        int left = 0 ;
        int right = s.length()-1;
        
        while (left  < right ){
            //check for digit or letter
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))){
                //
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }

            //check if lowercase
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
                return false;
            } 
            left++;
            right--;
        } return true;

    }
}
