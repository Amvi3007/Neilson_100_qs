package Day2;

import java.util.Stack;

public class DecodeString {
    public static String decodeString(String s) {
        Stack<String> st = new Stack();
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i)!=']'){
                st.push(String.valueOf(s.charAt(i)));
            }
            else{
                StringBuilder sb = new StringBuilder();
                while(!st.peek().equals("[")){
                    sb.insert(0,st.pop());
                }
                StringBuilder Group = new StringBuilder();
                st.pop();
                while(!st.isEmpty() && Character.isDigit(st.peek().charAt(0))){
                    Group.insert(0,st.pop());
                }
                int n = Integer.parseInt(Group.toString());
                StringBuilder rev = new StringBuilder();
                for(int j = 0;j<n;j++){
                    rev.append(sb);
                }
                st.push(rev.toString());
            }
        }
        StringBuilder ans = new StringBuilder();
            while(!st.isEmpty()){
                ans.insert(0,st.pop());
            }
        return ans.toString();
    }
    public static void main(String[] args) {
        System.out.print(decodeString("3[a2[c]]"));
    }
}
