public class n2_Queens {
    public static boolean is_safe(char board[][],int row,int col ){
       //Vertical upward
        for (int i=row-1;i>=0;i--){
            if(board[i][col]=='Q'){
                return false;
            }
        }
        //diag left up
        for (int i= row-1,j=col-1;i>=0&&j>=0;i--,j--){
            if (board[i][j]=='Q'){
                return false;
            }
        }
        //diag right up
        for (int i=row-1,j=col+1;i>=0&&j<board.length;i--,j++){
            if (board[i][j]=='Q'){
                return false;
            }
        }
        return true;

    }
    public static void n_Queens(char board[][],int row){
        if(row==board.length){
           /// printBoard(board);
            //count no of ways
            count++;
            return;
        }
        for(int j=0;j<board.length;j++){
            if (is_safe(board, row, j)){
                board[row][j]='Q';
                n_Queens(board,row+1);
                board[row][j]='.';
            }

        }
    }
    public static void printBoard(char board[][]){
        System.out.println("_____Chess Board______");
        for(int i=0;i< board.length;i++){
            for(int j=0;j<board.length;j++){
                System.out.print(board[i][j]+"");
            }
            System.out.println();
        }
    }
    static int count=0;
    public static void main(String[]args){
        int n=5;
        char board[][]=new char[n][n];
        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                board[i][j]='.';
            }
        }
        n_Queens(board,0);
        System.out.println("Total no of ways:"+count);
    }
}
