package Day2;

import java.util.HashMap;

public class Longest_repeating_char_replacement {
     public static int characterReplacement(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        int left = 0;
        int maxlen = 0;
        for(int i = 0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            int max = 0;
            for(int v : map.values()){
                max = Math.max(max,v);
            }
            if((i-left+1 - max)>k){
                map.put(s.charAt(left),map.getOrDefault(s.charAt(left),0)-1);
                if(map.get(s.charAt(left))==0){
                    map.remove(s.charAt(left));
                }
                left++;
            }

            maxlen = Math.max(maxlen,i-left+1);
        }
        return maxlen;
    }
    public static void main(String[] args) {
        String s = "AABABBA";
        int k = 1;
        System.out.print(characterReplacement(s, k));
    }

}
