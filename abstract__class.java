public class abstract__class {
    public static void main(String[] args) {
//        Horse badal = new Horse();
//        badal.walk();
//        badal.eat();
//        badal.change_color();
//        System.out.println("Color: " + badal.color);
//
//        Chicken murga = new Chicken();
//        murga.walk();
//        murga.eat();
//        murga.change_color();
//        System.out.println("Color: " + murga.color);

        Mustang g = new Mustang();
        g.walk();
        g.eat();
    }
}

abstract class Janwar {
    String color;

    Janwar() {
        System.out.println("Animal constructor called");
        color = "brown";
    }

    void eat() {
        System.out.println("Animal eats");
    }

    abstract void walk();
}

class Horse extends Janwar {
    Horse() {
        System.out.println("Horse constructor called");
    }

    void change_color() {
        color = "dark brown";
    }

    void walk() {
        System.out.println("Walks like a horse");
    }
}

class Mustang extends Horse {
    Mustang() {
        System.out.println("Mustang constructor called");
    }
}

class Chicken extends Janwar {
    void change_color() {
        color = "red";
    }

    void walk() {
        System.out.println("Walks like a chicken");
    }
}
