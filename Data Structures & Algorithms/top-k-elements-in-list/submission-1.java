class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        //return array of ints
        //k = how many numbers to return 
        //Goal: return the k most frequenet elemetns within the nums array

        //1- Keep track of integer frequency 


    /*Count frequency of each number.
        Create buckets — an array of lists — where index = frequency.
        Iterate from the highest frequency bucket down to collect top k elements.*/
        
        
        
        //Counting frequiencies
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums){
            freqMap.put(num, freqMap.getOrDefault(num, 0 ) + 1);
        }

        // Step 2: Create buckets (index = frequency)
        List<Integer>[] buckets = new List[nums.length + 1]; // max frequency = nums.length
        for (int key : freqMap.keySet()) {
            int freq = freqMap.get(key);
            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(key);
        }

        // Step 3: Collect top k frequent elements
        List<Integer> result = new ArrayList<>();
        for (int i = buckets.length - 1; i >= 0 && result.size() < k; i--) {
            if (buckets[i] != null) {
                result.addAll(buckets[i]);
            }
        }

        // Convert list to array
        int[] topK = new int[k];
        for (int i = 0; i < k; i++) {
            topK[i] = result.get(i);
        }

        return topK;
    }
}
