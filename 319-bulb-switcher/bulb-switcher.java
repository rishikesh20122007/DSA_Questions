class Solution {
    public int bulbSwitch(int n) {
        if(n == 0) return 0;
        if(n == 1) return 1;
        double m = Math.sqrt(n);
        return (int) m;
    }
}