class Solution {
    public long solution(int[] weights) {
        long count = 0;
        long[] weight = new long[1001];
        for(int i = 0; i < weights.length; i++){
            weight[weights[i]]++;
        }
        for(int i = 100; i < weight.length; i++){
            if(weight[i] == 0) continue;
            count += weight[i] * (weight[i] - 1) / 2;

            if(i * 2 <= 1000){
                count += weight[i] * weight[i * 2];
            }

            if(i * 3 % 2 == 0 && i * 3 / 2 <= 1000){
                count += weight[i] * weight[i * 3 / 2];
            }

            if(i * 4 % 3 == 0 && i * 4 / 3 <= 1000){
                count += weight[i] * weight[i * 4 / 3];
            }
        }
        return count;
    }
}