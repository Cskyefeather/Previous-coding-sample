public enum Keys {
    UP(-1,0),
    DOWN(1,0),
    LEFT(0,-1),
    RIGHT(0,1),
    OTHER(0,0);

    int row;
    int col;

    Keys(int row, int col) {
        this.col = col;
        this.row = row;
    }



}

