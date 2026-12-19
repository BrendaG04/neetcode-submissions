class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        
        int res = 0 ;
        int currSum = 0 ;

        for (int i = 0 ; i < k -1; i++){
            currSum += arr[i];
        }

        for (int i = 0 ; i <= arr.length - k; i++ ){
            currSum += arr[i + k - 1];
            if ((currSum / k ) >= threshold){
                res++;
            }
            currSum -= arr[i];
        }
        return res;
    }
}