import java.util.Scanner;
public class factorial__by_func {
    public static int factorial(int a){
        int f=1;
        for(int i=1; i<=a; i++){
            f=f*i;
        }
    return f;}
    public static int binocoffe(int a,int b){
        int fac_n=factorial(a);
        int fac_r=factorial(b);
        int fac_nmr=factorial(a-b);
        int binocoffe= fac_n/(fac_r*fac_nmr);
    return binocoffe;}
//    public static boolean isprime(int a){
//        boolean isprime= true;
//        for (int i=2; i<a-1; i++){
//            if(a%i==0){
//                isprime=false;
//                break;
//            }
//        }return isprime;
//    }
    public static boolean isprime(int n){
        boolean isprime= true;
        for (int i=2; i<=Math.sqrt(n);i++){
            if(n%i==0){
                isprime = false;
            }
        }
        return isprime;
    }
    public static void primesinrange(int n){
        for (int i=2; i<n; i++){
            if (isprime(i)== true){
                System.out.print(i +" ");
            }

        }System.out.println();
    }
    public static void binTodecimal(int binum){
        int mynum=binum;
        int pow=0;
        int decnum=0;
        while(binum>0){
            int lastdigit= binum%10;
            decnum=decnum+lastdigit*(int) Math.pow(2,pow);

            pow++;
            binum=binum/10;
        }
        System.out.println("binary =" + mynum+ "  decimal ="+decnum);
    }
    public static void deciTobin(int a){
        int mynum= a;
        int pow=0;
        int binum=0;
        while(a>0){
            int rem= a%2;
            binum=binum + rem*(int) Math.pow(10,pow);
            pow++;
            a=a/2;


        }
        System.out.println("Binary form of"+mynum+"="+binum);
    }
    public static int reverse_number(int num){
        int revrse_num=0;
        while (num>0){
            int lastdigit =num%10;
            num=num/10;
            revrse_num=(revrse_num*10)+lastdigit;
        }

        return revrse_num;
    }
    public static boolean is_palindrome(int num1){
        int revrse_num= reverse_number(num1);
        if(reverse_number(num1)==num1){
            return true;
        }else return false;
    }
    public static void main(String[]args){
       System.out.println(factorial(6));
        System.out.println(binocoffe(5,4));
        System.out.println(isprime(997));
        primesinrange(345);
        binTodecimal(1011011);
        deciTobin(5);
        System.out.println(is_palindrome(1234));
    }

}
