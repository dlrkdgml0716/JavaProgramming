import java.util.*;
class Solution {
    static int min = Integer.MAX_VALUE;
    public int solution(int n, int[][] wires) {
        for(int i = 0; i < wires.length; i++){
            solve(n, wires, i);
        }
        return min;
    }
    public void solve(int n, int[][] wires, int target){
        Set<Integer> current = new HashSet<>();
        for(int i = 0; i < wires.length; i++){
            if(i == target) continue;
            current.add(wires[i][0]);
            current.add(wires[i][1]);
            break;
        }

        boolean changed = true;
        while(changed){
            changed = false;
            for(int i = 0; i < wires.length; i++){
                if(i == target) continue;
                int a = wires[i][0];
                int b = wires[i][1];

                if(current.contains(a) && !current.contains(b)){
                    current.add(b);
                    changed = true;
                }
                else if(current.contains(b) && !current.contains(a)){
                    current.add(a);
                    changed = true;
                }
            }
        }

        min = Math.min(min, Math.abs((n-current.size()) - current.size()));
    }
}