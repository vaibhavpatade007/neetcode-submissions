class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
         Map<String,List<String>> result = new HashMap<>();
        for (String s: strs){
            char[] word= new char[26];
            for (char c: s.toCharArray()){
                word[c-'a']++;
            }
            String key = Arrays.toString(word);
            result.putIfAbsent(key, new ArrayList<>());
            result.get(key).add(s);
        }
        return result.values().stream().toList();
    }
}
