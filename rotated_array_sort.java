public class rotated_array_sort {
    public static int rotate_arr_sort(int arr[],int key,int si,int ei){
        if (si>ei){
            return -1;
        }
        int mid= (si+ei)/2;
        if (arr[mid]==key){
            return mid;
        }
        if (arr[si]<=arr[mid]){
            if (arr[si]<=key && key<=arr[mid]){
                return rotate_arr_sort(arr,key,si,mid-1);
            }
            else { return rotate_arr_sort(arr,key,mid+1,ei);}
        }
        else {if(arr[mid]<=key && key<=arr[ei]){
            return rotate_arr_sort(arr,key,mid+1,ei);

        }
        else{
            return rotate_arr_sort(arr,key,si,mid-1);
        }
        }
    }
    public static void main(String[]args){
        int arr[]={4,5,6,7,0,1,2,3};
        int key=0;
        int final_val=rotate_arr_sort(arr,key,0,arr.length-1);
        System.out.println(final_val);

    }
}
