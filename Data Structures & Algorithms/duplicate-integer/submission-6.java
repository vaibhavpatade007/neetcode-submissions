class Solution {
    public boolean hasDuplicate(int[] nums) {
        if (nums.length==0) return false;
        Set<Integer> nos = new HashSet<>();

        for(int no: nums){
            if(!nos.add(no)) return true;
        }
        return false;
    }
}