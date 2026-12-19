class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int maxCount = 0; 
        int res = 0;

        for (int num : nums){
            map.put(num, map.getOrDefault(num, 0 )  + 1);
            if (map.get(num)> maxCount){
                res = num;
                maxCount = map.get(num);
            }
        }        
        return res;

    }
}