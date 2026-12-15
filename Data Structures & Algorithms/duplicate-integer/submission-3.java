class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> checkDuplicates = new HashSet<>();
        for (int i=0; i< nums.length; i++){
            if (!checkDuplicates.add(nums[i])){
                return true;
            }
        }
        return false;
    }
}
