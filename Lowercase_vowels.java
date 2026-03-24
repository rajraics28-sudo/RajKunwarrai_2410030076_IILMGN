import java.util.Scanner;
public class Lowercase_vowels {
    public static int lowercae(String str){
        int len= str.length();
        int vowels_count=0;
        for (int i=0;i<len;i++){
            char ch= str.charAt(i);
            if (Character.isLowerCase(ch)==true){
                if (ch=='a'|| ch=='e'|| ch=='i'||ch=='o'||ch=='u'){
                    vowels_count++;
                }

            }
        }
        return vowels_count;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String ");
        String str= sc.next();
        System.out.println(lowercae(str));


    }
}
