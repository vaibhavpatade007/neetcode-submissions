class Solution {
    public boolean hasDuplicate(int[] nums) {
        if (nums.length == 0) return false;
        Set<Integer> numberSet = new HashSet<Integer>();

        for(int number: nums){
            if(numberSet.contains(number)){
                return true;
            }
            numberSet.add(number);
        }
        return false;
    }
}