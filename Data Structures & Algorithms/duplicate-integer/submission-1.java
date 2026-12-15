class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> checkNos = new HashSet<>();
        int size = nums.length;
        for(int i=0; i<=size-1; i++){
            if(checkNos.contains(nums[i])){
                return true;
            } 
            checkNos.add(nums[i]);
        }
        return false;
    }
}
