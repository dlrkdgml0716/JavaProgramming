import java.util.*;
class Main
{
    static int[] month = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    public int solution(int X, int[][] H) {
        int count = 0;
        int day = X-1;

        Set<Integer> date = new HashSet<>();
        for(int i = 0; i < H.length; i++){
            int temp = 0;
            for(int j = 0; j < H[i][0]-1; j++){
                temp += month[j];
            }
            temp += (H[i][1]-1);
            date.add(temp);
        }

        for(int i = 0; i < 365; i++){
            if((day%7 == 5 || day%7 == 6) || date.contains(i)) count++;
            day++;
        }
        return count;
    }
}