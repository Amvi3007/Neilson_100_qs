package Day9;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Happy_number {
    static HashSet<Integer> set = new HashSet<>();
    public static boolean isHappy(int n) {
        if(n == 1){
            return true;
        }
        if(set.contains(n))return false;
        set.add(n);
        List<Integer> list = helper(n);
        int sum = 0;
        for(int i = 0;i<list.size();i++){
            sum+=list.get(i)*list.get(i);
        }
        return isHappy(sum);
    }
    public static List<Integer> helper(int n){
        List<Integer> list = new ArrayList<>();
        while(n!=0){
            int ld = n%10;
            list.add(ld);
            n = n/10;
        }
        return list;
    }

    public static void main(String[] args) {
        System.out.print(isHappy(91));
    }

}
