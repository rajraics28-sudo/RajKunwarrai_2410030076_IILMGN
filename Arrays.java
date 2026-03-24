import java.util.Scanner;
public class Arrays {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
//        //Declaration and memory allocation
//        int []marks= new int[8];
//        int[]marks={1,2,3,4,5,6,7,8,};
//        System.out.println(marks[4]);
//      ////**** initialisation
//
//       int [] marks;
//       marks= new int[5];
//      marks[0] = 10;
//        marks[1] = 11;
//        marks[2] = 12;
//        marks[3] = 13;
//        marks[4] = 14;
//        System.out.println(marks[1]);


//         Declaration and memory allocation and initialisation
      // int []marks={10,20,30,40,50,60,70,80,90};
//        System.out.println(marks[3]);
//        System.out.println(marks.length);
//        float []marks={10,20,30,40,50,60,70,80,90};
//       System.out.println(marks[3]);
//        System.out.println(marks.length);*/

        //String []marks={"Anand prakash Rai","Sanju devi","Raj kunwar Rai","Divyansh Rai"};
        //for (int i= marks.length-1;i>=0;i--)
        //System.out.println(marks[i]);
//** using "for each" loop
//       String []marks={"Anand prakash Rai","Sanju devi","Raj kunwar Rai","Divyansh Rai"};
//        System.out.println("using for each loop ");
//        for(String element:marks){
//            System.out.println(element);


  ///////***********MULTI DIMENSIONAL ARRAY
      //2-D Array
//        int [][] flats;
//        flats=new int[2][3];
//        flats[0][0]= 101;
//        flats[0][1]= 102;
//        flats[0][2]= 103;
//        flats[1][0]= 104;
//        flats[1][1]= 105;
//        flats[1][2]= 106;
//        for (int i=0;i<flats.length;i++){
//            for (int j=0;j<flats[i].length;j++){
//                System.out.println(flats[i][j]);
//
//            }
//
//        }

        /*PRACTICE QUESTION ON ARRAY*/


          ///**** Question 1= Create an array of 5 floats and calculate their sum
//        float []num={10.0f,20.0f,30.0f,40.0f,50.0f};
//        float sum=0;
//        for(float element:num){
//            sum=sum+element;
//
//        }System.out.println("The value of sum is\n"+sum);

        //***Question 2=write a program to find out whether a given integer  is present in an array or not

//        float []mark={10.0f,20.0f,30.0f,40.0f,50.0f};
//        float num= sc.nextFloat();/40.0f
//        boolean isInArray= false;
//        for(float element:mark){
//            if(num==element){
//                isInArray=true;
//                break;
//            }
//
//
//        }if (isInArray){
//
//        System.out.println("The value is present in an arays");}
//        else {
//            System.out.println("The value is not present in an array");
//        }

        ///*Question 3= calcualte the average maks of an array containing marks of all students in physics using for each loop
//        int []marks={52,45,85,75,96,69};
//        int sum=0;
//        int avg=0;
//        for(int elements:marks){
//            sum=sum+elements;
//            avg=(sum)/ marks.length;
//
//
//        }System.out.println("The average of all student physics number is\n"+avg);

        //*Question 4=Create a java program to add two matrices of size 2x3
        int [][]mat1={{1,2,3},
                      {4,5,6}};
        int [][]mat2={{5,2,3},
                {8,5,9}};


}} 
