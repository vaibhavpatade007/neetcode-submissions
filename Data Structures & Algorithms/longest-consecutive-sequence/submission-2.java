class Solution {
    public int longestConsecutive(int[] nums) {
        int seq =0;
        if (nums.length==1) return 1;
        Set<Integer> nos = new HashSet<>();
        for (int n: nums){
            nos.add(n);
        }

        for (Integer num:nums){
            if (!nos.contains(num-1)){
                int length = 1;
                while (nos.contains(num+length)){
                    length++;
                }
                seq = Math.max(seq, length);
            }
        }
        return seq;
    }
}
