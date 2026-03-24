import java.util.Scanner;
public class product_by_functions {
    public static int multiply(int a,int b){
        int product= a*b;
        return product;
    }
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the value of A\n");
        int a=sc.nextInt();
        System.out.println("Enter the value of B\n ");
        int b= sc.nextInt();
        int prod=multiply(a,b);
        System.out.println("product ="+prod);
    }
}
