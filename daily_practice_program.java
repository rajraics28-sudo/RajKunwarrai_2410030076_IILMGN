import java.util.Scanner;
public class daily_practice_program {
    public static void kadanes_algo(int arr[]){
        int max_sum=Integer.MIN_VALUE;
        int curr_sum=0;
        for (int i=0;i< arr.length;i++){
            curr_sum+=arr[i];
            if (curr_sum<0){
                curr_sum=0;
            }
            max_sum=Math.max(curr_sum,max_sum);

        }
        System.out.println("max sum= "+max_sum);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of List");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        kadanes_algo(arr);

    }
}