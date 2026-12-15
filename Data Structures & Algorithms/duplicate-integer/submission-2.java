class Solution {
    public boolean hasDuplicate(int[] nums) {
       int size = nums.length;
        HashSet<Integer> compartor = new HashSet<>();
        for (int i=0; i<size; i++){
            if (!compartor.add(nums[i])){
                return true;
            }
        }
        return false;
    }
}
