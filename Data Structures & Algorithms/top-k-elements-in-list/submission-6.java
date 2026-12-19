class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        //O(n)

        //map will store each number as a key and its frequency as the value.
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num: nums){
            map.put(num, map.getOrDefault(num,0)+1);
        }

        //Buckets for each frequency
        //create an array of lists where index = frequency.
        List<Integer> [] buckets = new List[nums.length + 1];
        //For each number in the map: Find its frequency. Place the number in the bucket corresponding to that frequency.
        for (int key : map.keySet()){
            int freq = map.get(key);
            if (buckets[freq] == null){
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(key);
        }

        //Start from the highest frequency bucket (end of array).
        //Add elements from non-empty buckets until we have k elements in result.
        List<Integer> result = new ArrayList<>();
        for (int i = buckets.length - 1 ; i >= 0 && result.size() < k; i--){
            if( buckets[i] != null){
                result.addAll(buckets[i]);
            }
        }

        //Convert the collected top k elements into an integer array and return it.
        int [] topK= new int[k];
        for (int i = 0 ; i < k ; i++){
            topK[i] = result.get(i);
        }
        return topK;
    }
}
