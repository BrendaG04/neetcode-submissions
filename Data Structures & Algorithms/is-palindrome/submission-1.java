class Solution {
    public boolean isPalindrome(String s) {
        
        int left = 0 ;
        int right = s.length()-1;

        while (left < right){
            //moves left pointer if its not a alphanumeric
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            //moves right pointer if its not a alphanumeric
            while(left < right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }

            //compares characters (case insensitive)
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
                return false;
            }

            //continute moving pointers
            left++;
            right--;

        } 
        //if all match
        return true;
    }
}
