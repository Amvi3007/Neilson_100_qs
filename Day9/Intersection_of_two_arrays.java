package Day9;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class Intersection_of_two_arrays {
     public static int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0;i<nums1.length;i++){
            set.add(nums1[i]);
        }

        LinkedHashSet<Integer> set2 = new LinkedHashSet<>();
        for(int i = 0;i<nums2.length;i++){
            if(set.contains(nums2[i])){
                set2.add(nums2[i]);
            }
        }
        int[] ans = new int[set2.size()];
        int i = 0;
        for(int s : set2){
            ans[i++] = s;
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums1 = new int[]{4, 9, 5};
        int[] nums2 = new int[]{9, 4, 9, 8, 4};
        int[] ans = intersection(nums1, nums2);
        for(int i = 0;i<ans.length;i++){
            System.out.print(ans[i]+" ");
        }
    }
}
