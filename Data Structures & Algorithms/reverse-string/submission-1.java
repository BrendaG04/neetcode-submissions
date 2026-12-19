class Solution {
    public void reverseString(char[] s) {
        


        //Two pointers

        //while L < r till they meet
        //sAVE L value in temp
        //replace L value with R value
        //replace R value with temp value
        //increase L pointer
        //DECREASE R pointer


        int l = 0;
        int r = s.length - 1 ;

        while(l < r){
            char temp = s[l];
            s[l] = s[r];
            s[r] = temp;
            l++;
            r--;
        }
    }
}