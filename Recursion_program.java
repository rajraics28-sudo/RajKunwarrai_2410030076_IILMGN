public class Recursion_program {
    public static int optimized(int a,int n){
        if (n==0){
            return 1;
        }
        int halfpowersq = optimized(a,n/2)*optimized(a,n/2);
        if (n%2!=0){
            halfpowersq=a*halfpowersq;
        }
        return halfpowersq;
    }
//    public static int power(int x,int n){
//        if (n==0){
//            return 1;
//        }
//        int xnm1=power(x,n-1);
//        int xn=x*xnm1;
//        return xn;
//
//    }
//    public static int last_occurance(int arr[],int key,int i){
//        if (i==arr.length){
//            return -1;
//        }
//        int isfound=last_occurance(arr,key,i+1);
//        if (isfound==-1 && arr[i]==key){
//            return i;
//        }
//        return isfound;
//    }
//    public static int first_occurance(int arr[],int key,int i){
//        if (i== arr.length){
//            return -1;
//        }
//        if (arr[i]==key){
//            return i;
//        }
//        return first_occurance(arr,key,i+1);
//    }
//    public static boolean issorted(int arr[],int i){
//        if (i== arr.length-1){
//            return true;
//        }
//        if (arr[i]>arr[i+1]){
//            return false;
//        }
//        return issorted(arr,i+1);
//    }
//    public static int fibonaaci(int n){
//        if (n==0 || n==1){
//            return n;
//        }
//        int fibm1=fibonaaci(n-1);
//        int fibm2=fibonaaci(n-2);
//        int fib=fibm1+fibm2;
//        return fib;
//    }
//    public static int print_sum(int n){
//        if(n==1){
//            return n;
//        }
//        int summ1=print_sum(n-1);
//        int sum=n+summ1;
//        return sum;
//    }
//    public static int factorial(int n){
//        if(n==0){
//            return 1;
//        }
//        int fnm1=factorial(n-1);
//        int fact=n*fnm1;
//        return fact;
//    }
//    public static void print_inc(int n){
//        if (n==1){
//            System.out.print(n+" ");
//            return;
//        }
//        print_inc(n-1);
//        System.out.print(n+" ");
//    }
//    public static void print_dec(int n){
//        if (n==1){
//            System.out.println(n);
//            return;
//        }
//        System.out.print(n+" ");
//        print_dec(n-1);
//    }
    public static void main(String[]args){
//        int n=3;
        //print_dec(n);
        //print_inc(10);
//        System.out.println(factorial(5));
//        System.out.println(print_sum(5));
//        System.out.println(fibonaaci(5));
//        int arr[]={1,2,3,4,5};
//        int key_value=5;
//        System.out.println(first_occurance(arr,key_value,0));
        //System.out.println(last_occurance(arr,key_value,0));
//        System.out.println(issorted(arr,0));
        //System.out.println(power(2,10));
        System.out.println(optimized(2,8));
    }
}
