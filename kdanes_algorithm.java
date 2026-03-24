public class kdanes_algorithm {
    public static void kadens_algo(int numbers[]){
        int max_sum= Integer.MIN_VALUE;
        int current_sum=0;
        for(int i=0; i< numbers.length;i++){
            current_sum=current_sum+numbers[i];
            max_sum=Math.max(current_sum,max_sum);
            if (current_sum<0){
                current_sum=0;
            }
        
        }
        System.out.println(max_sum);
    }
    public static void main(String[]args){
        int numbers[]={-5,0,4,-1,-2,1,0,-3};
        kadens_algo(numbers);
    }
}
