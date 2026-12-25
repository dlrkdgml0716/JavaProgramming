class Solution {
    static int count = 0;
    public int solution(int[][] points, int[][] routes) {
        int maxR = 0;
        int maxC = 0;
        for(int i = 0; i < points.length; i++){
            maxR = Math.max(maxR, points[i][0]);
            maxC = Math.max(maxC, points[i][1]);
        }

        int[][] robot = new int[routes.length][3];
        for(int i = 0; i < routes.length; i++){
            robot[i][0] = points[routes[i][0]-1][0];
            robot[i][1] = points[routes[i][0]-1][1];
            robot[i][2] = 1;
        }

        int remain = routes.length;
        while(remain > 0){
            int[][] map = new int[maxR+1][maxC+1];

            for(int i = 0; i < robot.length; i++){
                int r = robot[i][0];
                int c = robot[i][1];
                int index = robot[i][2];

                if(index == routes[i].length) continue;

                int target = routes[i][index] - 1;
                int targetR = points[target][0];
                int targetC = points[target][1];

                map[r][c]++;
                if(map[r][c] == 2) count++;

                if(r == targetR && c == targetC){
                    index++;
                    robot[i][2] = index;

                    if(index == routes[i].length){
                        remain--;
                        continue;
                    }

                    target = routes[i][index] - 1;
                    targetR = points[target][0];
                    targetC = points[target][1];
                }
                if(r < targetR) robot[i][0]++;
                else if(r > targetR) robot[i][0]--;
                else if(c < targetC) robot[i][1]++;
                else if(c > targetC) robot[i][1]--;
            }
        }
        return count;
    }
}