public class Interfaces {
    public static void main(String[]args){
        Queen q= new Queen();
        q.moves();

    }
}
interface Chessplayer{
    void moves();
}
class Queen implements Chessplayer{
    @Override
    public void moves() {
        System.out.println("up,down,right,left,diagonal-(in all directions)");
    }
}
class Rook implements Chessplayer{
    @Override
    public void moves() {
        System.out.println("up,down,right,left,");
    }
}
class King implements Chessplayer{
    @Override
    public void moves() {
        System.out.println("up,down,right,left,diagonal by one step");
    }
}