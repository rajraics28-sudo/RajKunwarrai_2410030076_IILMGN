public class Tiling_problem {
    public static int tiling_poblem(int n){
        if (n==0 || n==1){
            return 1;
        }
        int fnm1=tiling_poblem(n-1);
        int fnm2= tiling_poblem(n-2);
        int totways= fnm1+fnm2;
        return totways;
    }
    public static void main(String[]args){
        System.out.println(tiling_poblem(6));

    }
}
