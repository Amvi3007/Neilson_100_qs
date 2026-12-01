package Day3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->(Integer.compare(a[0],b[0])));
        List<List<Integer>> list = new ArrayList<>();
        for(int i = 0;i<intervals.length;i++){
            ArrayList<Integer> arr = new ArrayList<>();
            for(int j = 0;j<intervals[0].length;j++){
                arr.add(intervals[i][j]);
            }
            list.add(arr);
        }

        for(int i = 0;i<list.size()-1;i++){
            if(list.get(i).get(1)>= list.get(i+1).get(0)){
                int temp = Math.max(list.get(i).get(1),list.get(i+1).get(1));
                list.remove(i+1);
                list.get(i).set(1,temp);
                i--;
            }
        }

        int[][] ans = new int[list.size()][2];
        for(int i = 0;i<list.size();i++){
            ans[i][0] = list.get(i).get(0);
            ans[i][1] = list.get(i).get(1);
        }

        return ans;
    }
    public static void main(String[] args) {
        int[][] intervals = new int[][]{{4, 7}, {1, 4}};
        int[][] ans = merge(intervals);
        for(int i = 0;i<ans.length;i++){
            for(int j = 0;j<ans[0].length;j++){
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
        }
    }
}
