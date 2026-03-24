import java.util.Scanner;
public class Bit_manipulation {
//    public static void EvenorOdd(int n){
//        int bitmask=1;
//        if ((n&bitmask)==0){
//            System.out.println("Even number");
//        }
//        else {
//            System.out.println("Odd number");
//        }
//    }
//    public static int getithbit(int n,int i){
//        int bitmask= 1<<i;
//        if ((n&bitmask)==0){
//            return 0;
//        }
//        else {
//            return 1;
//        }
//    }
//    public static int setithbit(int n,int i){
//        int bitmask= 1<<i;
//       return n|bitmask;
//    }
//    public static int clearithbit(int n,int i){
//        int bitmask= ~(1<<i);
//        return n&bitmask;
//    }
//    public static int updateithbit(int n,int i,int newbit){
//        if(newbit==0){
//            return clearithbit(n,i);
//        }
//        else{
//            return setithbit(n,i);
//        }
//    }
//    public static int clear_ith_range (int n,int i,int j){
//        int a=((~0)<<(j+1));
//        int b=(1<<i)-1;
//        int bitmask=a|b;
//        return n&bitmask;
//
//    }
    public static boolean is_power_of_two(int n){
        return (n&(n-1))==0;
    }
    public static void main(String[]args){
//        Scanner sc= new Scanner(System.in);
//        System.out.println("Enter the number");
//        int n= sc.nextInt();
//        EvenorOdd(n);
//        System.out.println(updateithbit(10,1,0));
      //  System.out.println(clear_ith_range(10,2,4));
        System.out.println(is_power_of_two(8));

    }
}
