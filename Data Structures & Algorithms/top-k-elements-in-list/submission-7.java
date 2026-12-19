class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        

        //Map value and its frequency
        Map<Integer, Integer> map= new HashMap<>();
        for (int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        //Create buckets for each frequency to collect K elements
        List<Integer> [] buckets = new List[nums.length + 1];
        for (int key : map.keySet()){
            int freq = map.get(key);
            if (buckets[freq] == null){
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(key);
        }

        //Get k most
        List<Integer> result = new ArrayList<>();
        for (int i = buckets.length - 1 ; i >= 0 && result.size() < k ; i--){
            if (buckets[i] != null){
                result.addAll(buckets[i]);
            }
        }

        //convert k res into int []
        int [] topK =new int [k];
        for (int i = 0 ; i < k ; i++){
            topK[i] = result.get(i);
        }
        return topK;
    }
}
