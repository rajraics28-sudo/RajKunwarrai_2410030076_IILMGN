public class practice_searching {
    public static int binary_search(int numbers[],int key){
        int start=0;
        int end= numbers.length-1;
        while (start<=end){
            int mid= (start+end)/2;
            if (numbers[mid]==key){
                return mid;
            }if (numbers[mid]<key){
                start= mid+1;
            }else {
                end=mid-1;
            }
        }return -1;
    }
//    public static int linear_search(int numbers[],int key){
//        for (int i=0; i< numbers.length;i++){
//            if (numbers[i]==key){
//                return i;
//            }
//
//        }return -1;
//    }
    public static int largest(int numbers[]){
        int largest= Integer.MIN_VALUE;
        for (int i=0; i< numbers.length;i++){
            if (largest<numbers[i]){
                largest=numbers[i];
            }
        }
    return largest;}
    public static void main(String args[]){
        int number[]={2,4,6,8,10,12};
//        int key= 4;
//        System.out.println(binary_search(number,key));
//        System.out.println(linear_search(number,key));
        System.out.println("Largest number will be:"+largest(number));

    }
}