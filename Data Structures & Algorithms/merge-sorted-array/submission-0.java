class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        
        //pointer of last valid element in nums1
        int firstP = m - 1;

        //pointer of last element in nums2
        int secondP = n - 1;

        //pointer of last element in nums1
        int lastP = m + n - 1;

        //while both pointers run till zerro index
        while (firstP >= 0 && secondP >= 0){
            if (nums1[firstP] > nums2[secondP]){
                nums1[lastP--] = nums1[firstP--]; 
            }else {
                nums1[lastP--] = nums2[secondP--];
            }
        }


        //edge case in case nums2 has more elements
        while (secondP >= 0){
            nums1[lastP--] = nums2[secondP--];
        }
    }
}