class Solution {
    public boolean isPrefixString(String s, String[] words) {
     
        int i = 0;
        int m = s.length();

        for(String word : words){
            int n = word.length();
            for(int j = 0; j < n; j++){
                if(i < m && word.charAt(j) == s.charAt(i)) {
                    ++i;
                }
                else{
                    return false;
                }
            }
            if(i == m){
                return true;
            }
        }

        return false;
    }
}