public class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int res = 0; // count of subarrays meeting the condition
        int curSum = 0; // sum of current window

        //Add the first k-1 elements to prepare the window.
        //We don’t check yet because we haven’t reached k elements.
        for (int i = 0; i < k - 1; i++) {
            curSum += arr[i];
        }

        for (int L = 0; L <= arr.length - k; L++) {
            curSum += arr[L + k - 1]; //add new element entering window
            if ((curSum / k) >= threshold) {
                res++; //if average ≥ threshold, increment count
            }
            curSum -= arr[L]; //// remove element leaving window
        }

        return res;
    }
}