import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GradingTests {
	// TODO: match up the unicode chars that you are using here so that the tests work properly
	char treasurePiece = '\u20AC';
	char nmePiece = '\u2623'; 
	char playerPiece = '\u2654'; 
	char exitPiece = '\u262E';
	

    @Test
    public void sizeTest(){
        int size = 5;
        Board b = new Board(size);
        assertEquals(size, b.size);
    }

    @Test
    public void setEnemies() {
        int size = 9;
        Board b = new Board(size);
        b.setEnemies(5);

        //Make sure there's the right number of enemies
        int countEnemies = 0;
        for(int i=0;i<b.size;i++){
            for(int j=0;j<b.size;j++){
                if(b.board[i][j] != null && ((Piece)(b.board[i][j])).symbol == nmePiece){
                    countEnemies++;
                }
            }
        }
        assertEquals(5,countEnemies);

        //Make sure they are linked to the instance variable
        for(int i=0; i<b.enemies.length;i++){
            Coord loc = b.enemies[i];
            assertEquals(nmePiece, ((Piece)(b.board[loc.row][loc.col])).symbol);
        }
    }

    @Test
    public void setTreasure() {
        //There is no instance variable, so count the number
        Board b = new Board(9);
        b.setTreasure(4);
        int val = -1;
        boolean allSame = true;
        int countTreasure = 0;
        for(int i=0;i<b.size;i++){
            for(int j=0;j<b.size;j++){
                if(b.board[i][j] != null && ((Piece)(b.board[i][j])).symbol == treasurePiece){
                    Treasure t = (Treasure)b.board[i][j];
                    assertTrue(t.value >= 100);
                    assertTrue(t.value <= 1000);
                    assertEquals(0,t.value%100);
                    if(val < 0){
                        val = t.value;
                    }
                    if(t.value != val){
                        allSame = false;
                    }
                    countTreasure++;
                }
            }
        }
        assertFalse(allSame);
        assertEquals(4,countTreasure);
    }

    @Test
    public void setPlayer() {

        //Setting it at lower right hand courner and checking the instance variable
        int size=8;
        Board b = new Board(size);
        b.setPlayer(new Coord(size-1,size-1));
        assertEquals(playerPiece, ((Piece)(b.board[size-1][size-1])).symbol);
        assertEquals(playerPiece, ((Piece)(b.board[b.myLoc.row][b.myLoc.col])).symbol);
    }

    @Test
    public void setExit() {
        //Count that there is exactly 1 exit on the board.  Doesn't matter where it is, since it is random
        Board b = new Board(9);
        b.setExit();
        int countExit = 0;
        for(int i=0;i<b.size;i++){
            for(int j=0;j<b.size;j++){
                if(b.board[i][j] != null && ((Piece)(b.board[i][j])).symbol == exitPiece){
                    countExit++;
                }
            }
        }
        assertEquals(1,countExit);
    }

    @Test
    public void testSetup(){
        int size = 5;
        Board b = new Board(size);
        Player player = new Player("player");
        b.setPlayer(new Coord(size-1,size-1));
        b.setEnemies(2);
        b.setTreasure(1);
        b.setExit();

        System.out.println(b);
    }

    @Test
    public void isValidCoordTest() {
        //Choosing size 5 to make sure it's based on size, not max
        int size = 5;
        Board b = new Board(size);
        int outLeft = -1;
        int outTop = -1;
        int outRight = size + 1;
        int outBottom = size + 1;
        int validLoc = size/2; //integer division truncates
        Coord topMiddle = new Coord(outTop,validLoc);
        Coord topLeft = new Coord(outTop, outLeft);
        Coord topRight = new Coord(outTop, outRight);
        Coord bottomMiddle = new Coord(outBottom, validLoc);
        Coord bottomLeft = new Coord(outBottom, outLeft);
        Coord bottomRight = new Coord(outBottom, outRight);
        Coord middleLeft = new Coord(validLoc, outLeft);
        Coord middleRight = new Coord(validLoc, outRight);
        Coord validMid= new Coord(validLoc,validLoc);
        Coord validUpperLeft= new Coord(0,0);
        Coord validLowerRight= new Coord(size-1,size-1);
		//
		//  Your Board class should have the method isValid(). 
		//  These are the tests to ensure we can move Pieces correctly. If you named your method differently...
		//  ...Please change your code to use isValid() rather than these test cases.
		//

        assertEquals(false, b.isValid(topMiddle));
        assertEquals(false, b.isValid(topRight));
        assertEquals(false, b.isValid(topLeft));
        assertEquals(false, b.isValid(bottomMiddle));
        assertEquals(false, b.isValid(bottomRight));
        assertEquals(false, b.isValid(bottomLeft));
        assertEquals(false, b.isValid(middleLeft));
        assertEquals(false, b.isValid(middleRight));
        assertEquals(true, b.isValid(validMid));
        assertEquals(true,b.isValid(validUpperLeft));
        assertEquals(true, b.isValid(validLowerRight));
    }
}