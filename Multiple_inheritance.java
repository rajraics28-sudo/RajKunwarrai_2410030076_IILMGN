public class Multiple_inheritance {
    public static void main (String[]args){
        Dog tiger= new Dog();
        tiger.legs=4;
        tiger.eat();
        System.out.println(tiger.legs);

    }
}
class Animals {
    String color;
    void eat(){  
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("Breathes");
    }
}
class Mammals extends Animalsk {
    int legs;
}
class Dog extends Mammals{
    String bread;
}
