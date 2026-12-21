import java.util.*;

public class Main{
    static int[] row = {0, 1, 1, 1};
    static int[] col = {1, 1, 0, -1};
    public static void main(String[] args){
        int[] answer = solve(
                new int[][]{{1,1}, {1,2}, {1,3}, {1,4}, {1,6}},
                new int[][]{{1,5}, {3,3}, {5,5}, {7,7}, {9,9}}
        );
        System.out.print(Arrays.toString(answer));
    }
    static public int[] solve(int[][] B, int[][] W){
        int[][] map = new int[19][19];
        for(int[] b : B){
            int x = b[0];
            int y = b[1];
            map[x-1][y-1] = 1;
        }
        for(int[] w : W){
            int x = w[0];
            int y = w[1];
            map[x-1][y-1] = -1;
        }

        for(int i = 0; i < 19; i++){
            for(int j = 0; j < 19; j++){
                if(map[i][j] != -1) continue;

                for(int k = 0; k < 4; k++){
                    int count = 1;
                    int px = i - row[k];
                    int py = j - col[k];
                    while(px >= 0 && px < 19 && py >= 0 && py < 19 && map[px][py] == 1){
                        count++;
                        px -= row[k];
                        py -= col[k];
                    }

                    int nx = i + row[k];
                    int ny = j + col[k];
                    while(nx >= 0 && nx < 19 && ny >= 0 && ny < 19 && 1 == map[nx][ny]){
                        count++;
                        nx += row[k];
                        ny += col[k];
                    }

                    if(count == 5) return new int[]{i+1, j+1};
                }
            }
        }
        return new int[]{-1, -1};
    }
}