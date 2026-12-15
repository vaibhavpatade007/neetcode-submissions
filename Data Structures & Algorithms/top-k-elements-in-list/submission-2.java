class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] resArr = new int[k];
        Map<Integer, Integer> noVsCount = new HashMap<>();
        for (int i : nums){
            noVsCount.putIfAbsent(i,0);
            noVsCount.put(i,noVsCount.get(i)+1);
        }
        noVsCount = noVsCount.entrySet().stream()
                .sorted((x,y)-> y.getValue().compareTo(x.getValue()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,(e1,e2)-> e1, LinkedHashMap::new));

        Iterator<Map.Entry<Integer, Integer>> itr = noVsCount.entrySet().iterator();
        for (int i=0; i< k; i++){
            if (itr.hasNext())
                resArr[i] = itr.next().getKey();
            else
                break;
        }
        return resArr;
    }
}
