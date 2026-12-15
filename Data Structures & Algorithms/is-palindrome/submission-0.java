class Solution {
    public boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length()-1;
        while (start<end){
            Character first = s.charAt(start);
            Character second = s.charAt(end);

            if (!Character.isLetterOrDigit(first)){
                start++;
                continue;
            }

            if (!Character.isLetterOrDigit(second)){
                end--;
                continue;
            }

            if (Character.toLowerCase(first) != Character.toLowerCase(second)) return false;
            start++;
            end--;
        }
        return true;
    }
}
