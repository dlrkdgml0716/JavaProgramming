class Solution {
    public int[] solution(int[] sequence, int k) {
        int left = 0;
        int right = 0;
        int sum = 0;
        int min = Integer.MAX_VALUE;
        int[] answer = new int[2];
        while(right < sequence.length){
            sum += sequence[right];
            while(sum > k){
                sum -= sequence[left];
                left++;
            }
            if(sum == k){
                int len = right - left + 1;
                if(len < min){
                    min = len;
                    answer[0] = left;
                    answer[1] = right;
                }
            }
            right++;
        }
        return answer;
    }
}