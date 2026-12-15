class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] out = new int[k];
        Map<Integer, Integer> countMap = new HashMap<>();
        List<Integer> bucket[] = new ArrayList[nums.length+1];
        for (int i: nums){
            countMap.merge(i, 1, Integer::sum);
        }

        for (Integer key: countMap.keySet()){
            Integer freq = countMap.get(key);
            if (bucket[freq]==null){
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(key);
        }

        int index=0;
        for (int i= nums.length; i>=0; i--){
            if (bucket[i]!=null){
                for (int val: bucket[i]){
                    out[index++] = val;
                    if (index>=k) return out;
                }
            }
        }
        return out;
    }
}
