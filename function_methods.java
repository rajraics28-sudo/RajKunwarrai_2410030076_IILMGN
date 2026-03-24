import java.util.Scanner;
public class function_methods {
    public static int calculatesum(int num1, int num2){
        int sum= num1+num2;
        return sum;
        //return sum ;
    }
    public static void main(String[]args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter value of A");
        int a= sc.nextInt();
        System.out.println("Enter value of B");
        int b= sc.nextInt();
        int sum= calculatesum(a,b);

        System.out.println(sum);

    }
}
