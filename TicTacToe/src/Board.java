import java.lang.classfile.Signature;

public class Board {
    private static final int SIZE = 3;
    private Cell[][] cells;

    public Board(){
        cells = new Cell[SIZE][SIZE];

        for(int i=0;i<SIZE;i++){
            for(int j=0;j<SIZE;j++){
                cells[i][j] = new Cell(i,j);
            }
        }
    }

    public void display(){
        System.out.println("-----------------------------------------");
        for (int i=0;i<SIZE;i++){
            for(int j=0;j<SIZE;j++){
                System.out.print("| ");
                Symbol sym = cells[i][j].getSymbol();

                if(sym==Symbol.EMPTY){
                    System.out.print(" ");
                }else{
                    System.out.print(sym);
                }
            }
            System.out.println("|");
            System.out.println("------------------------------------");
        }
    }


    public boolean isValidMove(int row, int col){
        if(row>=SIZE || row<0 || col>=SIZE || col<0 )return false;

        return cells[row][col].isEmpty();
    }

    public void placeSymbol(int row, int col, Symbol symbol){
        cells[row][col].setSymbol(symbol);
    }

    public Boolean checkWinner(){
        // row check;
        for(int i=0;i<SIZE;i++){
            Symbol sym = cells[i][0].getSymbol();
            if(sym == Symbol.EMPTY)continue;

            if(sym == cells[i][1].getSymbol() && sym == cells[i][2].getSymbol())return true;
        }

        //col check
        for(int i=0;i<SIZE;i++){
            Symbol sym = cells[0][i].getSymbol();

            if(sym == Symbol.EMPTY)continue;

            if(sym == cells[1][i].getSymbol() && sym == cells[2][i].getSymbol())return true;
        }

        //diagonal check

            Symbol sym = cells[0][0].getSymbol();

            if(sym != Symbol.EMPTY && sym == cells[1][1].getSymbol() && sym == cells[2][2].getSymbol())return  true;



        //Anti diagonalcheck

            Symbol sym2 = cells[0][2].getSymbol();

            if(sym2 != Symbol.EMPTY && sym2 == cells[1][1].getSymbol() && sym2 == cells[2][0].getSymbol())return  true;


            return false;

    }

    public boolean isBoardFull(){
        for(int i=0;i<SIZE;i++){
            for(int j=0;j<SIZE;j++){
                if(cells[i][j].isEmpty())return false;
            }
        }

        return true;
    }

}
