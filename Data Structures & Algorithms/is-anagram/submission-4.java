class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length()!=t.length()) return false;
        Map<Character, Integer> source = new HashMap<>();
        Map<Character, Integer> target = new HashMap<>();
        for (int i=0; i< s.length(); i++){
            source.put(s.charAt(i), source.getOrDefault(s.charAt(i), 0)+1);
            target.put(t.charAt(i), target.getOrDefault(t.charAt(i), 0)+1);
        }

        for(Map.Entry<Character,Integer> entry: source.entrySet()){
            if(!Objects.equals(entry.getValue(), target.get(entry.getKey()))){
                return false;
            }
        }
        return true;
    }
}
