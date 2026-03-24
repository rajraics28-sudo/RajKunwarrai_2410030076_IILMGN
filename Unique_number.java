public class Unique_number {
    public static int Unique_numbe(int arr[]){
        int result=0;
        for(int idx=0; idx< arr.length;idx++){
            result=result^arr[idx];

        }
        return result;
    }
    public static void main(String[]args){
        int arr[]={10,20,30,40,50,50,40,30,20,10};
        System.out.println(Unique_numbe(arr));
    }

}
