public class Cell {
    private int col;
    private int row;
    private Symbol symbol;

    public Cell(int row,int col){
        this.row = row;
        this.col = col;
        symbol = Symbol.EMPTY;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public boolean isEmpty() {
        return symbol == Symbol.EMPTY;
    }
}
