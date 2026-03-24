public class Method__overloading {
    public static void main(String[]args){
        Calculator calc=new Calculator();
        System.out.println(calc.sum(15,19));
        System.out.println(calc.sum((float)15.25,(float)19.01));
        System.out.println(calc.sum(15,19,11));


    }
}
class Calculator{
    int sum(int a,int b){ 
        return a+b;
    }
    float sum(float a,float b){
        return a+b;
    }
    int sum(int a,int b,int c){
        return a+b+c;
    }
}