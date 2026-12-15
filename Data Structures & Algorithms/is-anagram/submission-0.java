class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        Map<Character, Integer> charCount = new HashMap<>();
        for(int i=0; i< s.length(); i++){
            if(charCount.containsKey(s.charAt(i))){
                charCount.put(s.charAt(i), charCount.get(s.charAt(i))+1);
            }else{
                charCount.put(s.charAt(i), 1);
            }
            if(charCount.containsKey(t.charAt(i))){
                charCount.put(t.charAt(i), charCount.get(t.charAt(i))-1);
            }else{
                charCount.put(t.charAt(i), -1);
            }
        }

        for(Integer val: charCount.values()){
            if(val!=0) return false;
        }
        return true;
    }
}
