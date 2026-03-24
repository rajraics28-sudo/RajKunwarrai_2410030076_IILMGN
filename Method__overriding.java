public class Method__overriding {
    public static void main(String[]args){
        Deer d=new Deer();
        d.eat();


    }
}
class Animalsk {
    void eat(){
        System.out.println("Eats everything");
    }
}
class Deer extends Animalsk {
    void eat(){
        System.out.println("Eats grass!!");
    }
}