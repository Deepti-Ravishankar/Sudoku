public class sodaku {
    private static final int SIZE = 9;
    public static void main(String[] args){
        int[][] board = {
            {5,3,0,0,7,0,0,0,0},
            {6,0,0,1,9,5,0,0,0},
            {0,9,8,0,0,0,0,6,0},
            {8,0,0,0,6,0,0,0,3},
            {4,0,0,8,0,3,0,0,1},
            {7,0,0,0,2,0,0,0,6},
            {0,6,0,0,0,0,2,8,0},
            {0,0,0,4,1,9,0,0,5},
            {0,0,0,0,8,0,0,7,9}
        };

        System.out.println("Original sudoku:");
        printBoard(board);

        if (solverSoduku(board)){
            System.out.println("\nSolved sudoku:");
            printBoard(board);
        }
        else{
            System.out.println("No solution exists.");
        }

    }

    private static boolean solverSoduku(int[][] board) {
        // TODO Auto-generated method stub
        for(int row=0;row<SIZE;row++){
            for(int col=0;col<SIZE;col++){
                if(board[row][col] == 0){
                    for(int num=1;num<SIZE;num++){
                        if(isSafe(board,row,col,num)){
                            board[row][col] = num;
                            if(solverSoduku(board)) return true;
                            board[row][col] = 0;
                    
                        }
                    }
                    return false;
                }
            }
        }
        return true;

    }

    private static boolean isSafe(int[][] board, int row, int col, int num) {
        // TODO Auto-generated method stub
        for(int i=0;i<9;i++){
            if(board[row][i] == num || board[i][col] == num) return false;
        }
        int startRow = row-row%3;
        int startCol = col-col%3;
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(board[startRow+i][startCol+j]==num) return false;
            }
        }
        return true;
    }

    private static void printBoard(int[][] board) {
        // TODO Auto-generated method stub
        for(int i=0;i<SIZE;i++){
            if(i%3==0 && i!=0){
                System.out.println("-----------");
            }
            for(int j=0;j<SIZE;j++){
                if(j%3==0 && j!=0){
                    System.out.println("|");
                }
                System.out.print(board[i][j]==0 ? "." : board[i][j]);
            }
            System.out.println();
        }
        throw new UnsupportedOperationException("Unimplemented method 'printBoard'");
    }
    
}
