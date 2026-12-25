class Solution {
    static int min;
    public int solution(int[][] cost, int[][] hint) {
        min = Integer.MAX_VALUE;
        int[] getHint = new int[cost.length];

        solved(cost, hint, 0, getHint, 0);

        return min;
    }
    public void solved(int[][] cost, int[][] hint, int currentCost, int[] getHint, int stage){
        if(currentCost >= min) return;

        if(stage == cost.length){
            min = Math.min(min, currentCost);
            return;
        }
        int useHint = Math.min(getHint[stage], cost.length-1);
        int nextCost = currentCost + cost[stage][useHint];
        solved(cost, hint, nextCost, getHint, stage+1);

        if(stage != cost.length-1){
            int[] temp = getHint.clone();

            for(int j = 1; j < hint[stage].length; j++){
                temp[hint[stage][j]-1]++;
            }
            solved(cost, hint, nextCost + hint[stage][0], temp, stage+1);
        }
    }
}