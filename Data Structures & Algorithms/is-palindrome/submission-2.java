class Solution {
    public boolean isPalindrome(String s) {
        
        //O(n) time  each character is proccesed at least once
        //O(1) space only pointers are being used and no extra data structures are used




        int left = 0 ;
        int right = s.length()-1;

        while (left < right){
            //moves left pointer if its not a alphanumeric  (filtes out spcaes,punctuation,etc..)
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))){
                //keeps ponting right until a valid character is found
                left++;
            }
            //moves right pointer if its not a alphanumeric  (filtes out spcaes,punctuation,etc..)
            while(left < right && !Character.isLetterOrDigit(s.charAt(right))){
                //keeps ponting left until a valid character is found
                right--;
            }

            //compares characters (case insensitive)
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
                return false;
            }

            //continute moving pointers if match is found
            left++;
            right--;

        } 
        //if all match
        return true;
    }
}
