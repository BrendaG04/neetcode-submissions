class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        int firstP = 0;
        int secondP = numbers.length-1;

        while (firstP < secondP){
            int sum = numbers[firstP] + numbers[secondP];
            if (sum > target){
                secondP--;
            } else if (sum < target){
                firstP++;
            } else {
                return new int [] {firstP+1, secondP+1};
            }
        }
        return new int[]{};
    }
}
