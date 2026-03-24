public class maxsum_subarrays {
    public static void max_sumsubarr(int number[]){
        int currsum=0;
        int maxsum= Integer.MIN_VALUE;
//        int prefix[]= new int[number.length];
//        prefix[0]=number[0];
//        for (int i=1; i< prefix.length; i++){
//            prefix[i]=prefix[i-1]+number[i];
//        }

        for (int i=0; i< number.length;i++){
            int start=i;
            for (int j=0; j< number.length;j++){
                int end=j;
                currsum= 0;
//                        start==0? prefix[end]:prefix[end]-prefix[start-1];
                for(int k=start; k<=end;k++){
                    currsum+=number[k];
                }
                System.out.println(currsum);
                if (maxsum<currsum){
                    maxsum=currsum;
                }
            }

        }
        System.out.println("max sum="+maxsum);
    }
    public static void main(String args[]){
        int number[]={1,2,3,4,5,6};
        max_sumsubarr(number);


    }
}
