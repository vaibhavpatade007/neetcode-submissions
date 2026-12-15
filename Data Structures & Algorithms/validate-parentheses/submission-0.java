class Solution {
    public boolean isValid(String s) {
        if (s.isBlank()) return true;
        Stack<Character> paranthesisChecker = new Stack<>();
        Map<Character, Character> bracesMap = new HashMap<>();
        bracesMap.put('}','{');
        bracesMap.put(']','[');
        bracesMap.put(')','(');
        for (int i=0; i< s.length(); i++){
            if (bracesMap.containsKey(s.charAt(i))){
                if (!paranthesisChecker.empty() && paranthesisChecker.peek() == bracesMap.get(s.charAt(i))){
                    paranthesisChecker.pop();
                }else {
                    return false;
                }
            }else {
                paranthesisChecker.push(s.charAt(i));
            }
        }
        return paranthesisChecker.isEmpty();
    }
}
