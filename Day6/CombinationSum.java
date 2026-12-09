package Day6;
import java.util.*;

class CombinationSum{
    public static List<List<Integer>> combination(int[] candidates,int target){
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        solve(0,current,result,candidates,target);
        return result;
    }
    public static void solve(int index,List<Integer> current,List<List<Integer>> result,int[] candidates,int target){
        if(index >= candidates.length){
            return ;
        }
        if(target<0){
            return ;
        }

        if(target == 0){
            result.add(new ArrayList<>(current));
            return ;
        }

        current.add(candidates[index]);
        solve(index, current, result, candidates, target-candidates[index]);
        current.remove(current.size()-1);

        solve(index+1, current, result, candidates, target);
    }
    public static void main(String[] args) {
        int[] candidates = new int[]{2, 3, 6, 7};
        int target = 7;

        List<List<Integer>> list = combination(candidates, target);
        for(int i = 0 ; i< list.size();i++){
            System.out.println(list.get(i));
        }
    }
}