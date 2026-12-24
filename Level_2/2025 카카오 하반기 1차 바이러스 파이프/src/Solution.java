class Solution {
    static int max;
    public int solution(int n, int infection, int[][] edges, int k) {
        max = 0;
        boolean[] visited = new boolean[n];
        visited[infection-1] = true;
        solved(edges, k, 0, 1, visited);
        return max;
    }
    public void solved(int[][] edges, int k, int depth, int current, boolean[] visited){
        max = Math.max(max, current);
        if(depth == k){
            return;
        }
        for(int i = 0; i < 3; i++){
            boolean[] temp = visited.clone();
            int nextCurrent = current;
            boolean changed = true;
            while(changed){
                changed = false;

                for(int j = 0; j < edges.length; j++){
                    int a = edges[j][0] - 1;
                    int b = edges[j][1] - 1;

                    if(edges[j][2] == i+1 && temp[a] != temp[b]){
                        temp[a] = true;
                        temp[b] = true;
                        nextCurrent++;
                        changed = true;
                    }
                }
            }
            solved(edges, k, depth+1, nextCurrent, temp);
        }
    }
}