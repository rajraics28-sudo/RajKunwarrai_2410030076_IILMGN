import java.util.Arrays;
public class in_built_sort {
    public static void print_arr(int arr[]){
        for (int i=0; i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[]args){
        int arr[]={4,7,8,1,5,2,3,6};
        Arrays.sort(arr);
        print_arr(arr);
    }
}
