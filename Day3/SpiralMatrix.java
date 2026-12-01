package Day3;
import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    static ArrayList<Integer> arr = new ArrayList<>();
    public static  List<Integer> spiralOrder(int[][] matrix){
        int count = matrix.length*matrix[0].length;
        int left = 0;
        int right = matrix[0].length-1;
        int top = 0;
        int bottom = matrix.length-1;

        while(count>0){
            for(int i = left;i<=right;i++){
                arr.add(matrix[top][i]);
                count--;
            }
            top++;

            for(int i = top;i<=bottom;i++){
                arr.add(matrix[i][right]);
                count--;
            }
            right--;

            if(count>0){
                for(int i = right;i>=left;i--){
                    arr.add(matrix[bottom][i]);
                    count--;
                }
                bottom--;

                for(int i = bottom;i>=top;i--){
                    arr.add(matrix[i][left]);
                    count--;
                }
                left++;
            }
        }

        return arr;
    }

    public static void main(String[] args) {
        int[][] matrix = new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        List<Integer> arr = spiralOrder(matrix);
        for(int i = 0;i<arr.size();i++){
            System.out.print(arr.get(i)+" ");
        }
    }
}
