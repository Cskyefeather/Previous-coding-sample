public abstract class Piece {
    char symbol;

    public Piece(char symbol) {
        this.symbol = symbol;
    }

    public String toString(){
        return symbol + "";
    }
}

