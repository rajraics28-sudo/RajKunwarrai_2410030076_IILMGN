public class set_bits {
    public static int count_setbits(int start,int end){
        int n=start^end;
        int set_bits=0;
        while (n!=0){
            n=n&(n-1);
            set_bits++;
        }
        return set_bits;
    }
    public static void main(String[]args){
        int start=10;
        int end=7;
        System.out.println(count_setbits(start,end));
    }
}
