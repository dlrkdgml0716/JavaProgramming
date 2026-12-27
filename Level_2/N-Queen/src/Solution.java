class Solution {
    static int count = 0;
    static int[] row = {-1, -1, -1, 0, 1, 1, 1, 0};
    static int[] col = {-1, 0, 1, 1, 1, 0, -1, -1};
    public int solution(int n) {
        int[][] map = new int[n][n];
        solve(n, map, 0);
        return count;
    }
    public void solve(int n, int[][] map, int current){
        if(current == n){
            count++;
            return;
        }
        for(int j = 0; j < n; j++){
            boolean isPossible = true;
            for(int d = 0; d < 8; d++){
                int nx = current + row[d];
                int ny = j + col[d];
                while(nx >= 0 && nx < n && ny >= 0 && ny < n){
                    if(map[nx][ny] == 1){
                        isPossible = false;
                        break;
                    }
                    nx += row[d];
                    ny += col[d];
                }
                if(!isPossible) break;
            }
            if(isPossible){
                map[current][j] = 1;
                solve(n, map, current+1);
                map[current][j] = 0;
            }
        }
    }
}