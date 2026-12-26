import java.util.*;
class Solution {
    static int[] row = {-1, 0, 1, 0};
    static int[] col = {0, 1, 0, -1};
    public int solution(int[][] land) {
        int lenR = land.length;
        int lenC = land[1].length;
        boolean[][] visited = new boolean[lenR][lenC];
        int[] oil = new int[lenC];

        for(int i = 0; i < land.length; i++){
            for(int j = 0; j < land[i].length; j++){
                if(land[i][j] == 1 && !visited[i][j]){
                    sovled(land, visited, i, j, oil);
                }
            }
        }

        int max = 0;
        for(int i = 0; i < oil.length; i++){
            max = Math.max(max, oil[i]);
        }
        return max;
    }
    public void sovled(int[][] land, boolean[][] visited, int r, int c, int[] oil){
        Queue<int[]> q = new ArrayDeque<>();
        Set<Integer> set = new HashSet<>();

        int count = 0;
        q.offer(new int[]{r, c});
        visited[r][c] = true;

        while(!q.isEmpty()){
            int[] temp = q.poll();
            int x = temp[0];
            int y = temp[1];

            count++;
            set.add(y);
            for(int i = 0; i < 4; i++){
                int nx = x + row[i];
                int ny = y + col[i];

                if(nx >= 0 && nx < land.length &&
                        ny >= 0 && ny < land[1].length &&
                        land[nx][ny] == 1 && !visited[nx][ny]){
                    q.offer(new int[]{nx, ny});
                    visited[nx][ny] = true;
                }
            }
        }
        for(int column : set) oil[column] += count;
    }
}