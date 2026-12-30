class Solution {
    public int solution(int storey) {
        int count = 0;
        StringBuilder sb = new StringBuilder(String.valueOf(storey));

        for(int i = sb.length()-1; i >= 0; i--){
            int n = sb.charAt(i) - '0';

            if(i != 0 && (n > 5 ||
                    (n == 5 && sb.charAt(i-1) - '0' >= 5))){

                count += 10-n;
                sb.setCharAt(i, '0');

                int temp = sb.charAt(i-1) - '0' + 1;
                sb.setCharAt(i-1, (char)(temp + '0'));
            }
            else if(n > 5){
                count += 10-n;
                sb.setCharAt(i, '0');
                sb.insert(0, 1);
            }
        }

        for(int i = 0; i < sb.length(); i++){
            count += sb.charAt(i) - '0';
        }

        return count;
    }
}