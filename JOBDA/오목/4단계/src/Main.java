import java.util.*;
public class Main {
    static int[] row = {0,1,1,1};
    static int[] col = {1,1,0,-1};
    static int[] result = new int[4];
    public static void main(String[] args) {
        solve(
                new int[][]{{5,2}, {5,3}, {5,4}, {5,5}, {9,9}},
                new int[][]{{5,1}, {5,6}, {1,1}, {2,2}}
        );
        System.out.println(Arrays.toString(result));
    }
    public static void solve(int[][] B, int[][] W) {
        int[][] map = new int[19][19];
        for(int[] b : B){
            map[b[0]-1][b[1]-1] = 1;
        }
        for(int[] w : W){
            map[w[0]-1][w[1]-1] = -1;
        }

        for(int i = 0; i < 19; i++){
            for(int j = 0; j < 19; j++){
                if(map[i][j] != 1) continue;

                map[i][j] = 0;
                if(isWin(map)){
                    result[0] = i+1;
                    result[1] = j+1;
                    return;
                }

                map[i][j] = 1;
            }
        }
        Arrays.fill(result, -1);
    }
    public static boolean isWin(int[][] map){
        for(int i = 0; i < 19; i++){
            for(int j = 0; j < 19; j++){
                if(map[i][j] != 0) continue;

                for(int k = 0; k < 4; k++){
                    int px = i - row[k];
                    int py = j - col[k];
                    int count = 1;
                    while(px >= 0 && px < 19 && py >= 0 && py < 19 && map[px][py] == 1){
                        count++;
                        px -= row[k];
                        py -= col[k];
                    }

                    int nx = i + row[k];
                    int ny = j + col[k];
                    while(nx >= 0 && nx < 19 && ny >= 0 && ny < 19 && map[nx][ny] == 1){
                        count++;
                        nx += row[k];
                        ny += col[k];
                    }
                    if(count == 5) {
                        result[2] = i+1;
                        result[3] = j+1;
                        return true;
                    }
                }
            }
        }
        return false;
    }
}