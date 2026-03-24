public class freinds_pairing_problem {
    public static int freinds_pairing(int n){
        if (n==1 || n==2){
            return n;
        }
        int fnm1=freinds_pairing(n-1);
        int fnm2=freinds_pairing(n-2);
        int pairways=(n-1)*fnm2;
        int totways= fnm1+pairways;
        return totways;
    }
    public static void main(String[]args){
        System.out.println(freinds_pairing(5));
    }
}
