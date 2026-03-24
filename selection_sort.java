public class selection_sort {
    public static void selec_sort(int arr[]){
        for (int i=0; i< arr.length-1;i++){
            int min_pos=i;
            for (int j=i+1;j< arr.length;j++){
                if (arr[min_pos]>arr[j]){
                    min_pos=j;
                }
            }
            int temp= arr[min_pos];
            arr[min_pos]=arr[i];
            arr[i]=temp;
        }
    }
    public static void print_arr(int arr[]){
        for (int i=0; i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[]args){
        int arr[]={5,6,7,2,3,1,4};
        selec_sort(arr);
        print_arr(arr);

    }
}
