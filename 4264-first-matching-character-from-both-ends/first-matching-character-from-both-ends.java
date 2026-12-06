class Solution {
    public int firstMatchingIndex(String s) {
        
        int num = s.length();
        for(int i = 0; i <= num / 2; i++){
            if(s.charAt(i) == s.charAt(num - 1 - i)) {
                return i;
            }
        }
        return -1;
    }
}