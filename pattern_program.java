import java.util.Scanner;
public class pattern_program {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("enter the number:-\n");
//        int n= sc.nextInt();
//        for (int i=2; i<=n-1;i++){
//            if (n%i==0){
//                System.out.println("Number is Not Prime");
//                break;
//            }else{
//                System.out.println("Number is prime");
//                break;
//            }
//
//
//        }
//        System.out.println("enter the number");
//    int number= sc.nextInt();
//    while (number>0){
//        int revernumber= number % 10;
//        System.out.println(revernumber+" ");
//        number=number / 10;
//    }
//       // System.out.println(number);

//
//        System.out.println("Enter the number \n");
//        int n= sc.nextInt();
//        int rev=0;
//        while (n>0){
//            int lastdigit =n%10;
//            rev=(rev*10)+lastdigit;
//            n=n/10;
//
//        }
//        System.out.println(rev);


//        System.out.println("enter a number \n");
//        int n= sc.nextInt();
//        if (n==2){
//            System.out.println("n is prime number");
//        }
//        else{
//            boolean isprime= true;
//            for (int i=2; i<=n-1; i++){
//                if (n % i==0){
//                    isprime=false;
//                }
//            }
//            if (isprime==true){
//                System.out.println("n is prime number");
//            }
//            else{
//                System.out.println("n is not a prime number");
//            }
//        }

//        System.out.println("enter the numers to find factorial of a given number");
//        int n= sc.nextInt();
//        int facto= 1;
//        for (int i=1; i<=n;i++){
//            facto *=i;
//
//        }
//        System.out.println("factorial="+facto);

//

        //*Time zone converter
//        System.out.println(" Enter the day");
//        int day= sc.nextInt();
//        System.out.println("Enter the hour");
//        int hour= sc.nextInt();
//        System.out.println("Enter the minutes");
//        int minutes= sc.nextInt();
//
//        hour+=5;
//        minutes+=30;
//
//        if (minutes>=60){
//            hour++;
//            minutes-=60;
//
//        }if (hour>=24){
//            day++;
//            hour-=24;
//        }
//        System.out.println("day:-"+day);
//        System.out.println("hour:-"+hour);
//        System.out.println("minutes:-"+minutes);

        //** print the star pattern

//        for (int line= 1; line<=4; line++){
//            for (int star=1; star<=line; star++){
//                System.out.print("*");
//            } System.out.println();
//        }
     //** print the inverted star pattern
//        System.out.println("Enter the number of pattern\n");
//        int n= sc.nextInt();
//        for (int line= 1; line<=n; line++){
//            for (int star=1; star<=n-line+1;star++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
         //*** print the half pyramid pattern
//        System.out.println("Enter the numbers\n");
//        int n= sc.nextInt();
//        for (int line=1; line<=n; line++){
//            for (int num=1; num<=line; num++){
//                System.out.print(num);
//            }
//            System.out.println();
//        }
        //* Print character pattern
//        System.out.println("Enter the number for pattern");
//        int n= sc.nextInt();
//        char ch= 'A';
//        for (int line=1; line<=n; line++){
//            for (int cha=1; cha<=line;cha++){
//                System.out.print(ch);
//                ch++;
//
//            }
//            System.out.println();
//        }

        //** Top most star pattern *or* Right most star pattern

//        System.out.println("Enter the number");
//        int n= sc.nextInt();
//        for (int row=1; row<=n; row++){
//           for (int col=1; col<=n; col++){
//               if (row+col<=or>=n+1){
//                   System.out.print("* ");
//               } else {
//                   System.out.print(" ");
//               }
//           }
//            System.out.println();
//        }

        //*** bottom most star pattern
//        System.out.println("Enter the number");
//        int n= sc.nextInt();
//        for (int row=1; row<=n; row++){
//            for (int col=1; col<=n; col++){
//                if (row>=col){
//                    System.out.print(" * ");
//                }
//            }
//            System.out.println();
//        }
        ///*** X pattern star
//        System.out.println("Enter the numbers\n");
//        int n=5;
//        for (int row=1; row<=n;row++){
//            for (int col=1; col<=n;col++){
//                if (col-row==0||col+row==n+1 ){
//                    System.out.print("*");
//                }else{
//                    System.out.print("_");
//                }
//                }
//            System.out.println();
//        }
    }}
