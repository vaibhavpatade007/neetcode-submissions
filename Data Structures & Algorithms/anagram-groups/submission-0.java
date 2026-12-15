class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
      Map<String, List<String>> groupedStrs = new HashMap<>();
        for (String s: strs){
            char[] t = s.toCharArray();
            Arrays.sort(t);
            String k = String.valueOf(t);
            groupedStrs.computeIfAbsent(k, key-> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(groupedStrs.values());
    }
}
