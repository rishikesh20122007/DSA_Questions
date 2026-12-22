class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int count[] = new int[26];

        for(int i = 0; i < n; i++){
            count[s.charAt(i) - 'a']++;
        }
        
        Arrays.sort(count);
        int sum = 0;
        for(int i = 0; i < 26 - k; i++){
            sum = sum + count[i];
        }

        return sum;
    }
}