public class substring {
    public static String substring(String str,int si,int ei){
        String substr ="";
        for (int i=si;i<ei;i++){
            substr+=str.charAt(i);
        }
        return substr;
    }
    public static void main(String[]args){
        String name= "RAJKUNWARRAI";
        System.out.println(substring(name,0,4));

    }
}
