import java.util.*;
class Solution {
    public String solution(String p) {
        return solve(p);
    }
    public String solve(String p){
        if(p.isEmpty()) return "";
        int left = 0;
        int right = 0;
        String u = "";
        String v = "";

        for(int i = 0; i < p.length(); i++){
            if(p.charAt(i) == '(') left++;
            else right++;
            if(left == right){
                u = p.substring(0, i+1);
                v = p.substring(i+1);
                break;
            }
        }
        if(check(u)){
            return u + solve(v);
        }
        else{
            StringBuilder sb = new StringBuilder();
            sb.append("(");
            sb.append(solve(v));
            sb.append(")");
            for(int i = 1; i < u.length()-1; i++){
                if(u.charAt(i) == '(') sb.append(")");
                else sb.append("(");
            }
            return sb.toString();
        }
    }
    public boolean check(String s){
        Stack<Character> stack = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '('){
                stack.push('(');
            }
            else{
                if(stack.isEmpty()) return false;
                stack.pop();
            }
        }
        return stack.isEmpty();
    }
}