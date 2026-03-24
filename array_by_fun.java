public class array_by_fun {
//    public static int binarysearch(int numbers[],int key){
//        int start=0;
//        int end= numbers.length -1;
//        while(start<=end){
//            int mid=(start+end)/2;
//            if (numbers[mid]==key){
//                return mid;
//            }if (numbers[mid]<=key){
//                start=mid+1;
//            }
//            else{
//                end=mid-1;
//            }
//        }
//        return -1; }
//    public static void reverse(int numbers[]){
//        int first=0;
//        int last= numbers.length-1;
//        while (first<last){
//            int temp=numbers[last];
//            numbers[last]=numbers[first];
//            numbers[first]=temp;
//            first++;
//            last--;
//        }
//    }
//    public static void printpairs(int numbers[]){
//        for (int i=0; i<numbers.length;i++){
//            int current= numbers[i];
//            for (int j= i+1; j<numbers.length;j++){
//                System.out.print("("+current+","+numbers[j]+")");
//            }
//            System.out.println();
//        }
//
//    }
    public static void printsubarrays(int numbers[]){
        for (int i=0; i< numbers.length;i++){
            int start=i;
            for (int j=i; j< numbers.length;j++){
                int end=j;
                for (int k= start; k<=end;k++){
                    System.out.print(numbers[k]+" ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int number[]={2,4,6,8,10,};
//        reverse(number);
//        for (int i=0; i< number.length;i++){
//            System.out.print(number[i]+" ");
//        }
//        System.out.println();
//        printpairs(number);
//        int key= 10;
//        System.out.println(binarysearch(number,key));
        printsubarrays(number);
    }
}
