public class largest_string {
    public static void main(String[]args){
        String name[]= {"Raj","Divyansh","Rudraksh","mahi"};
        String largest= name[0];
        for (int i=1; i< name.length;i++){
           if( largest.compareTo(name[i])<0){
               largest=name[i];
           }
        }
        System.out.println(largest);
    }
}
