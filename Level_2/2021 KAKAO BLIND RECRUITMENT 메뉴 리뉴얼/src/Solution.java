import java.util.*;

class Solution {
    public String[] solution(String[] orders, int[] course) {
        List<String> li = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();

        for(int i = 0; i < orders.length; i++){
            char[] temp = orders[i].toCharArray();
            Arrays.sort(temp);
            orders[i] = new String(temp);
        }

        solve(orders, course, map);

        int[] max = new int[11];

        for(String key : map.keySet()){
            int len = key.length();
            int count = map.get(key);

            max[len] = Math.max(max[len], count);
        }

        for(String key : map.keySet()){
            int len = key.length();
            int count = map.get(key);

            if(count >= 2 && count == max[len]){
                li.add(key);
            }
        }

        Collections.sort(li);

        return li.toArray(new String[0]);
    }

    public void solve(String[] orders, int[] course,
                      Map<String, Integer> map){

        for(int i = 0; i < course.length; i++){
            int len = course[i];

            for(String order : orders){
                combination(len, "", order, 0, map);
            }
        }
    }

    public void combination(int size, String current, String order,
                            int start, Map<String, Integer> map){

        if(current.length() == size){
            map.put(current, map.getOrDefault(current, 0)+1);
            return;
        }

        for(int i = start; i < order.length(); i++){
            combination(size, current + order.charAt(i),
                    order, i+1, map);
        }
    }
}