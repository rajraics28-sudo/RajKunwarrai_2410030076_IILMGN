public class quick_sort {
    public static void print_arr(int arr[]){
        for (int i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void quick_sort(int arr[],int si,int ei){
        if (si>=ei){
            return;
        }
        int pIdx=partition(arr,si,ei);
        quick_sort(arr,si,pIdx-1);//left part
        quick_sort(arr,pIdx+1,ei);//right part
    }
    public static int partition(int arr[],int si,int ei){
        int pivot=arr[ei];
        int i= si-1;
        for(int j=si;j<ei;j++){
            if (arr[j]<=pivot){
                i++;
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }

        }
        i++;
        int temp= pivot;
        arr[ei]=arr[i];
        arr[i]=temp;
        return i;
    }
    public static void main(String[]args){
        int arr[]={10,20,11,15,9,};
        quick_sort(arr,0,arr.length-1);
        print_arr(arr);

    }
}
