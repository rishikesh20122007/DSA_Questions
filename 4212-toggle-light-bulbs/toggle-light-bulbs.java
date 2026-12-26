class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> answer = new ArrayList<>();
        boolean[] on = new boolean[101];

        for(int n : bulbs){
            on[n] = !on[n];
        }

        for(int i = 1; i < 101; i++){
            if(on[i])  answer.add(i);
        }

        return answer;
    }
}