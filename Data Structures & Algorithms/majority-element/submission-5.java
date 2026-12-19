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

/*First num = 2
count.getOrDefault(2, 0) → returns 0

count.put(2, 0 + 1) → count = {2=1}

Is count.get(2) > maxCount? → 1 > 0 ✅

res = 2

maxCount = 1*/