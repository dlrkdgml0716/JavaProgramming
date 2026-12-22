import java.util.*;
class Main {
    static int[] month = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    public int solution(int X, int[][] H) {
        Set<Integer> date = new HashSet<>();

        for(int i = 0; i < 365; i++){
            int week = (X - 1 + i) % 7;
            if(week == 5 || week == 6){
                date.add(i);
            }
        }

        for(int[] h : H){
            int temp = getDate(h[0], h[1]);
            date.add(temp);
        }

        for(int[] h : H){
            int temp = getDate(h[0], h[1]);
            int week = (X - 1 + temp) % 7;

            if(week == 5){
                while(date.contains(temp)){
                    temp--;
                }
                if(temp >= 0) date.add(temp);
            }
            else if(week == 6){
                while(date.contains(temp)){
                    temp++;
                }
                if(temp < 365) date.add(temp);
            }
        }
        return date.size();
    }
    public int getDate(int m, int d){
        int temp = 0;
        for(int j = 0; j < m-1; j++){
            temp += month[j];
        }
        temp += d-1;
        return temp;
    }
}