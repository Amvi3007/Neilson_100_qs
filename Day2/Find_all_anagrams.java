package Day2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Find_all_anagrams {
    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        if(s.length()<p.length())return list;
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0;i<p.length();i++){
            map.put(p.charAt(i),map.getOrDefault(p.charAt(i),0)+1);
        }

        int k = p.length();
        HashMap<Character,Integer> map2 = new HashMap<>();
        for(int i = 0;i<k;i++){
            map2.put(s.charAt(i),map2.getOrDefault(s.charAt(i),0)+1);
        }
        if(map.equals(map2)){
            list.add(0);
        }
    
        for(int i = k;i<s.length();i++){
            map2.put(s.charAt(i-k),map2.getOrDefault(s.charAt(i-k),0)-1);
            if(map2.get(s.charAt(i-k)) == 0){
                map2.remove(s.charAt(i-k));
            }
            map2.put(s.charAt(i),map2.getOrDefault(s.charAt(i),0)+1);
            if(map.equals(map2)){
                list.add(i-k+1);
            }
        }
        return list;
    }
    public static void main(String[] args) {
        String s = "abab";
        String p = "ab";
        List<Integer> list = findAnagrams(s, p);
        for(int i = 0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }

    }
}
