class Solution {
    public int longestConsecutive(int[] nums) {
         int longest = 0;
        Set<Integer> input = new HashSet<>();
        for (int i: nums) {
            input.add(i);
        }

        for (int num: nums){
            if (!input.contains(num-1)){
                int count = 1;
                while (input.contains(num+1)){
                    num++;
                    count++;
                }
                longest = Math.max(longest, count);
            }
            if (longest> nums.length/2) break;
        }
        return longest;
    }
}
