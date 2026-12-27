import java.util.*;
class Solution {
    static List<Set<Integer>> keys;
    public int solution(String[][] relation) {
        keys = new ArrayList<>();

        for(int i = 1; i <= relation[0].length; i++){
            solve(relation, new HashSet<>(), 0, i);
        }
        return keys.size();
    }
    public void solve(String[][] relation, Set<Integer> current, int start, int size){
        if(current.size() == size){
            for(Set<Integer> key : keys){
                if(current.containsAll(key)) return;
            }

            Set<String> set = new HashSet<>();
            for(int i = 0; i < relation.length; i++){
                StringBuilder sb = new StringBuilder();

                for(int num : current){
                    sb.append(relation[i][num]);
                }

                set.add(sb.toString());
            }

            if(set.size() == relation.length) keys.add(new HashSet<>(current));
            return;
        }
        for(int i = start; i < relation[0].length; i++){
            current.add(i);
            solve(relation, current, i+1, size);
            current.remove(i);
        }
    }
}