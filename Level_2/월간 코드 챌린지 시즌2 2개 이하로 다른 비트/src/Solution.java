import java.util.*;
class Solution {
    public long[] solution(long[] numbers) {
        long[] answer = new long[numbers.length];
        for(int i = 0; i < numbers.length; i++){
            long target = numbers[i];
            StringBuilder binaryT = new StringBuilder(binary(target));

            for(int j = binaryT.length()-1; j >= 0 ; j--){
                if(binaryT.charAt(j) == '0') {
                    binaryT.setCharAt(j, '1');
                    if(j == binaryT.length()-1){
                        answer[i] = changeOrigin(binaryT.toString());
                        break;
                    }
                    else{
                        for(int k = j+1; k < binaryT.length(); k++){
                            if(binaryT.charAt(k) == '1'){
                                binaryT.setCharAt(k, '0');
                                break;
                            }
                        }
                        answer[i] = changeOrigin(binaryT.toString());
                        break;
                    }
                }
            }
        }
        return answer;
    }
    public String binary(long number){
        StringBuilder result = new StringBuilder();
        while(number > 0){
            long remain = number%2;
            result.insert(0, remain);
            number /= 2;
        }
        result.insert(0, 0);
        return result.toString();
    }
    public long changeOrigin(String binaryT){
        long w = 1;
        long origin = 0;
        for(int i = binaryT.length()-1; i >= 0; i--){
            int n = binaryT.charAt(i) - '0';
            origin += (n*w);
            w *= 2;
        }
        return origin;
    }
}