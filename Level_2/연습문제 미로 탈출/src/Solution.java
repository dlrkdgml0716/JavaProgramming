import java.util.*;
class Solution {
    static int[] row = {-1, 0, 1, 0};
    static int[] col = {0, 1, 0, -1};
    public int solution(String[] maps) {
        char[][] map = new char[maps.length][maps[0].length()];
        int x = 0;
        int y = 0;
        int lx = 0;
        int ly = 0;

        for(int i = 0; i < maps.length; i++){
            for(int j = 0; j < maps[i].length(); j++){
                map[i][j] = maps[i].charAt(j);
                if(map[i][j] == 'S'){
                    x = i;
                    y = j;
                }
                if(map[i][j] == 'L'){
                    lx = i;
                    ly = j;
                }
            }
        }
        int first = bfs(map, x, y, 'L');
        if(first == -1) return -1;

        int second = bfs(map, lx, ly, 'E');
        if(second == -1) return -1;

        return first + second;
    }
    public int bfs(char[][] map, int x, int y, char target){
        boolean[][] visited = new boolean[map.length][map[0].length];
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{x, y, 0});
        visited[x][y] = true;

        while(!q.isEmpty()){
            int[] temp = q.poll();
            int r = temp[0];
            int c = temp[1];
            int current = temp[2];

            if(map[r][c] == target){
                return current;
            }

            for(int i = 0; i < 4; i++){
                int nx = r + row[i];
                int ny = c + col[i];

                if(nx >= 0 && nx < map.length &&
                        ny >= 0 && ny < map[0].length &&
                        map[nx][ny] != 'X' &&
                        !visited[nx][ny]){

                    visited[nx][ny] = true;
                    q.offer(new int[]{nx, ny, current+1});
                }
            }
        }
        return -1;
    }
}