class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numberMap = new HashMap<Integer, Integer>();

        for(int i=0; i < nums.length; i++){
            int remaining = target - nums[i];
            if(numberMap.containsKey(remaining)){
                return new int[]{numberMap.get(remaining), i};
            } else {
                numberMap.put(nums[i], i);
            }
        }

        return new int[]{-1,-1};
    }
}