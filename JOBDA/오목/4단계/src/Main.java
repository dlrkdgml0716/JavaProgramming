import java.util.*;
public class Main {
    static int[] row = {0, 1, 1, 1};
    static int[] col = {1, 1, 0, -1};
    public static void main(String[] args) {
        int[] answer = solve(
                new int[][]{{1,1}, {1,2}, {1,3}, {1,4}, {1,6}},
                new int[][]{{3,1}, {5,3}, {7,5}, {9,7}}
        );
        System.out.println(Arrays.toString(answer));
    }
    public static int[] solve(int[][] B, int[][] W) {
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
                for(int r = 0; r < 19; r++){
                    for(int c = 0; c < 19; c++){
                        if(map[r][c] != 0) continue;
                        if(i == r && j == c) continue;

                        map[r][c] = 1;

                        if(isWin(map)){
                            return new int[]{i+1, j+1, r+1, c+1};
                        }
                        map[r][c] = 0;
                    }
                }
                map[i][j] = 1;
            }
        }
        return new int[]{-1, -1, -1, -1};
    }
    public static boolean isWin(int[][] map){
        for(int i = 0; i < 19; i++){
            for(int j = 0; j < 19; j++){
                if(map[i][j] != 1) continue;

                for(int k = 0; k < 4; k++){
                    int px = i - row[k];
                    int py = j - col[k];

                    if(px >= 0 && px < 19 &&
                            py >= 0 && py < 19 &&
                            map[px][py] == 1){
                        continue;
                    }
                    int count = 1;
                    int nx = i + row[k];
                    int ny = j + col[k];
                    while(nx >= 0 && nx < 19 &&
                            ny >= 0 && ny < 19 &&
                            map[nx][ny] == 1){
                        count++;
                        nx += row[k];
                        ny += col[k];
                    }
                    if(count == 5) return true;
                }
            }
        }
        return false;
    }
}