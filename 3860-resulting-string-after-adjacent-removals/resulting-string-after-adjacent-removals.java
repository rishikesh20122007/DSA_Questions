class Solution {
    public String resultingString(String s) {
        StringBuilder str = new StringBuilder();

        for(char ch : s.toCharArray()){
            if(str.length() > 0){
                int d = Math.abs(str.charAt(str.length() - 1) - ch);
                if(d == 25 || d == 1){
                    str.deleteCharAt(str.length() - 1);
                    continue;
                }
            }
            str.append(ch);
        }

        return str.toString();
    }
}