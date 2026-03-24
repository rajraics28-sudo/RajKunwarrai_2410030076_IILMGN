public class Sorting_practice {

    //*BUBBLE SORT

//    public static void Bubble_sort(int arr[]){
//        for (int i=0;i< arr.length-1;i++){
//            for (int j=0;j< arr.length-1-i;j++){
//                if(arr[j]>arr[j+1]){
//                    int temp= arr[j];
//                    arr[j]=arr[j+1];
//                    arr[j+1]=temp;
//                }
//            }
//        }
//    }
//    public static void print_arr(int arr[]){
//        for (int i=0; i< arr.length;i++){
//            System.out.println(arr[i]+" ");
//        }
//        System.out.println();
//    }
//    public static void main(String[]args){
//       int arr1[]={20,12,40,60,50,45};
//       Bubble_sort(arr1);
//       print_arr(arr1);
//    }

///** SELECTION SORT

//    public static void selection_sort(int arr[]){
//        for (int i=0;i< arr.length-1;i++){
//           int min_pos=i;
//           for (int j=i+1;j< arr.length;j++){
//                if (arr[min_pos]>arr[j]){
//                   min_pos=j;
//               }
//            }
//            int temp= arr[min_pos];
//            arr[min_pos]=arr[i];
//            arr[i]=temp;
//        }
//    }
//    public static void print_arr(int arr[]){
//       for (int i=0; i< arr.length;i++){
//           System.out.println(arr[i]+" ");
//        }
//        System.out.println();
//    }
//    public static void main(String[]args){
//        int arr[]={45,32,12,23,56,76,89,56};
//       selection_sort(arr);
//        print_arr(arr);
//
//    }

    public static void insertion_sort(int arr[]){
        for (int i=1;i< arr.length;i++){
            int curr= arr[i];
            int prev= i-1;
            while (prev>=0&& arr[prev]>curr){
                arr[prev+1]=arr[prev];
                prev--;
            }
            arr[prev+1]=curr;
        }
    }
    public static void print_arr(int arr[]){
       for (int i=0; i< arr.length;i++){
           System.out.println(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[]args){
        int arr[]={30,12,32,45,76,35,21,20};
        insertion_sort(arr);
        print_arr(arr);
    }
}