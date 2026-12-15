class Solution {
    public boolean hasDuplicate(int[] nums) {
        if (nums.length == 0) return false;

        Set<Integer> nos = new HashSet<Integer>();
        for(int i : nums){
            if (nos.add(i) == true){
                continue;
            } else{
                return true;
            } 
        }
        return false;
    }
}