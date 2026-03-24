public class Class__Objects {
    public static void main(String[]args){
        Pen p1= new Pen();
        p1.setColor("RED");
        System.out.println(p1.color);
        p1.setTip(6);
        System.out.println(p1.tip);

    }
}
class Pens {
    String color;
    int tip;
    void setColor(String newcolor){
        color=newcolor;
    }
    void SetTip(int newTip){
        tip= newTip;
    }
}
