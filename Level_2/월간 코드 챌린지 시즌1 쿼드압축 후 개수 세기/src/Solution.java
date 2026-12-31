class Solution {
    int zero = 0;
    int one = 0;
    public int[] solution(int[][] arr) {
        zero = 0;
        one = 0;
        solve(arr, 0, 0, arr.length);
        return new int[]{zero, one};
    }
    public void solve(int[][] arr, int r, int c, int len){
        int zeroCount = 0;
        int oneCount = 0;
        for(int i = r; i < r + len; i++){
            for(int j = c; j < c + len; j++){
                if(arr[i][j] == 0) zeroCount++;
                else oneCount++;
            }
        }
        if(zeroCount == len * len){
            zero++;
            return;
        }
        if(oneCount == len * len){
            one++;
            return;
        }
        int half = len / 2;

        solve(arr, r, c, half);
        solve(arr, r, c + half, half);
        solve(arr, r + half, c, half);
        solve(arr, r + half, c + half, half);
    }
}