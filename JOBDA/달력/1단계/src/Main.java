import java.util.*;

public class Main {
    public static void main(String[] args) {
        int answer = solve(28, 0);
        System.out.println(answer);
    }
    public static int solve(int N, int D) {
        int count = 0;
        for(int i = 0; i < N; i++){
            int day = (D + i) % 7;
            if(day == 5 || day == 6){
                count++;
            }
        }
        return count;
    }
}