package Day6;

public class power {
    public static double myPow(double x, int n) {
        return helper(x,n);
    }

    public static double helper(double x,long n){
        if(n==0)return 1;
        if(n==1)return x;
        double half = 1;
        if(n<0){
            n = -n;
            return 1/helper(x,n);
        }
        half = helper(x,n/2);
        if(n%2==0){
            return half*half;
        }
        return x*half*half;
    }

    public static void main(String[] args) {
        System.out.print(myPow(34, 5));
    }
}
