class Solution {
    public int[] solution(int[][] edges) {
        int[] answer = new int[4];
        int[] in = new int[1000001];
        int[] out = new int[1000001];

        for(int i = 0; i < edges.length; i++){
            in[edges[i][1]]++;
            out[edges[i][0]]++;
        }

        int total = 0;
        int eight = 0;
        int stick = 0;
        for(int i = 0; i < 1000001; i++){
            if(out[i] >= 2 && in[i] == 0) {
                answer[0] = i;
                total = out[i];
            }
            else if(out[i] == 2 && in[i] >= 2) eight++;
            else if(out[i] == 0 && in[i] >= 1) stick++;
        }

        answer[1] = total - stick - eight;
        answer[2] = stick;
        answer[3] = eight;

        return answer;
    }
}