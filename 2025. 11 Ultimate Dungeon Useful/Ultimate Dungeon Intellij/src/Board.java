import java.util.ArrayList;

public class Board {
    int size;
    Piece[][] board;
    Coord myLoc;
    Coord[] enemies;
    Player player;

    public Board(int size) {
        if (size < 3 || size > 10) {
            throw new IllegalArgumentException();
        }
        this.size = size;
        this.board = new Piece[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = null;
            }
        }
        myLoc = null;

    }

    public boolean isValid(Coord c) {
        if (c.row >= 0 && c.row < size) {
            if (c.col >= 0 && c.col < size) {
                return true;
            }
        }
        return false;
    }

    public Coord getRandomLoc() {
        boolean loc = true;
        while (loc) {
            int row = (int) (Math.random() * 10);
            int col = (int) (Math.random() * 10);
            Coord ranloc = new Coord(row, col);
            if (this.isValid(ranloc)) {
                if (board[ranloc.row][ranloc.col] == null) {
                    loc = false;
                    return ranloc;
                }
            }
        }
        return null;
    }



    public void setPlayer(Coord loc) {
        if (!this.isValid(loc)) {
            throw new IllegalArgumentException();
        }
        myLoc = loc;
        this.player = new Player("Player");

        if (board[loc.row][loc.col] == null) {
            board[loc.row][loc.col] = player;
        } else {
            throw new IllegalArgumentException("This spot is occupied.");
        }
    }


    public void setEnemies(int num) {
        this.enemies = new Coord[num];
        for (int i = 0; i < num; i++) {
            Coord ranloc = getRandomLoc();
            Enemy enemy = new Enemy();
            board[ranloc.row][ranloc.col] = enemy;
            enemies[i] = ranloc;
        }
    }

    public void setTreasure(int num) {
        for (int i = 0; i < num; i++) {
            Coord ranloc = getRandomLoc();
            Treasure treasure = new Treasure();
            board[ranloc.row][ranloc.col] = treasure;
        }
    }

    public void setExit() {
        Coord ranloc = getRandomLoc();
        Exit exit = new Exit();
        board[ranloc.row][ranloc.col] = exit;
    }

    public String toString() {
        String print = "   ";

        for (int i = 1; i < size + 1; i++) {
            print += i + " ";
        }
        print += "\n   ";
        for (int i = 0; i < size; i++) {
            print += "__";
        }
        print += "\n";


        for (int row = 0; row < size; row++) {
            char ascii = (char) (65 + row);
            print += ascii + " |";
            for (int col = 0; col < size; col++) {
                if (board[row][col] == null) {
                    print += "_ ";
                } else {
                    print += board[row][col] + " ";
                }
            }
            print += "|" + "\n";
        }

        print += "   ";
        for (int i = 0; i < size; i++) {
            print += "__";
        }

        return print;

    }


    /**
     * @ Para   Two integer, the increment of moving horizontally and vertically
     * @ Return the situation after the movePlayer

     * I make this method Msg instead of String
     * because it saves time to compare the String in the switch

     * MovePlayer helps the player to go to the desired coordinates
     * If the coordinate is invalid, return something else
     * Otherwise, it will move around, and allow the player to eat the Treasure.
     *
     */


    public Msg movePlayer(int deltaRow, int deltaCol) {
        Coord newLoc = new Coord(myLoc.row + deltaRow, myLoc.col + deltaCol);
        if (!this.isValid(newLoc)) {
            return Msg.LOCKED;
        }

        board[myLoc.row][myLoc.col] = null;
        this.myLoc = newLoc;

            Msg result = player.collide(board[myLoc.row][myLoc.col]);

            switch (result) {
                case Msg.FOUNDTREASURE -> {
                    System.out.println(result);
                    Treasure t = (Treasure) (board[myLoc.row][myLoc.col]);
                    System.out.println("It costs " + t.value + " euro.");
                    board[myLoc.row][myLoc.col] = player;
                }

                case Msg.GAMEOVER -> {
                    System.out.println(result);
                    board[myLoc.row][myLoc.col] = null;
                }

                case Msg.LEVELUP -> {
                    System.out.println(result);
                }

                default ->{
                    board[myLoc.row][myLoc.col] = player;
                }
        }

        return result;
    }

    /**
     * @Para        a location in the coordinate form
     * @ Return     an Arraylist that contain all the possible moves of the enemy
     * by comparing the newLoc and oldLoc, we forced the enemy to move, no stay.
     *
     */

    public ArrayList<Coord> getValidEnemyMove(Coord oldLoc) {
            ArrayList<Coord> MyValidMoves = new ArrayList<>();
            for (int j = 0; j < Keys.values().length; j++) {
                Keys move = Keys.values()[j];
                Coord newLoc = new Coord(oldLoc.row + move.row, oldLoc.col + move.col);
                if (this.isValid(newLoc) && (!(newLoc.equals(oldLoc)))) {
                    MyValidMoves.add(newLoc);
                }
            }
        return MyValidMoves;
    }



    /**
     *
     * @ Return String when some enemy hits the player!

     * We already create Coord[] enemies to record all the enemies
     *
     * From our ValidMove Array, we pick a random valid move
     * If this move hits the exit or hits each other,
     * then the enemy doesn't move in this round.
     * Otherwise, it will eat the treasure and kill the player.
     *
     * Finally, we renew Coord[] enemies
     */

    public String moveEnemies() {
        String gameover =  "";

        for (int i = 0; i < enemies.length; i++) {
            Enemy enemy = (Enemy) board[enemies[i].row][enemies[i].col];
            ArrayList<Coord> MyValidMoves  = getValidEnemyMove(enemies[i]);
            int rand =  (int) (Math.random() * MyValidMoves.size());
            Coord newLoc = MyValidMoves.get(rand);
            Msg result = enemy.collide(board[newLoc.row][newLoc.col]);

                switch (result) {
                    case Msg.TREASUREEATEN -> {
                        System.out.println(result);
                        board[newLoc.row][newLoc.col] = enemy;
                        board[enemies[i].row][enemies[i].col] = null;
                        enemies[i] = newLoc;

                    }
                    case Msg.GAMEOVER -> {
                        System.out.println(result);
                        board[newLoc.row][newLoc.col] = enemy;
                        board[enemies[i].row][enemies[i].col] = null;
                        gameover = "GAMEOVER";
                    }

                    case Msg.LOCKED -> {

                    }

                    default -> {
                        board[newLoc.row][newLoc.col] = enemy;
                        board[enemies[i].row][enemies[i].col] = null;
                        enemies[i] = newLoc;
                    }
                }

            if (gameover.equals("GAMEOVER")) {
                break;
            }
        }
        return gameover;
    }
}
