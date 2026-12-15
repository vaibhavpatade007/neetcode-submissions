class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numberMap = new HashMap<Integer, Integer>();

        for(int i=0; i< nums.length; i++){
            numberMap.put(nums[i], i);
        }

        for(int i=0; i < nums.length; i++){
            int remaining = target - nums[i];
            if(numberMap.containsKey(remaining) && numberMap.get(remaining) != i){
                return new int[]{i, numberMap.get(remaining)};
            }
        }

        return new int[]{-1,-1};
    }
}