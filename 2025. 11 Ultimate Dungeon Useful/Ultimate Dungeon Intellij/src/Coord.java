public class Coord {
    int row;
    int col;

    public Coord (int row, int col) {
        this.row = row;
        this.col = col;
        }

    public String toString(){
        return row + "," + col;
    }
}
