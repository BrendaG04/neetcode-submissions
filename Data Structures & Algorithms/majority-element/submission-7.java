class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int maxC = 0;
        int res = 0; //return the majority element

        for (int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
            if (map.get(num) > maxC){
                res = num;
                maxC = map.get(num);
            }
        }
        return res;
    }
}