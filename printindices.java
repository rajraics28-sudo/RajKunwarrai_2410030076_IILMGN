public class printindices {
    public static void print_indices(int arr[],int key,int start){
        if (start==arr.length){
            return;
        }
        if (arr[start]==key){
            System.out.println(start);
        }
        print_indices(arr,key,start+1);
    }
    public static void main(String[]args){
        int arr[] ={12,15,20,15,20,30};
        int key=20;
        int start=0;
        print_indices(arr,key,start);

    }
}
