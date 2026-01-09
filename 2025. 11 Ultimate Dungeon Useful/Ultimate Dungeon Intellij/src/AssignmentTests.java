import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;



public class AssignmentTests {
    char treasurePiece = '\u20AC';
    char nmePiece = '\u2623';
    char playerPiece = '\u2654';
    char exitPiece = '\u262E';


    @Test
    public void PlayerCollidetest(){
        Player p = new Player ("player");
        Treasure treasure = new Treasure();
        Enemy enemy = new Enemy();
        Exit exit = new Exit();

        assertEquals(Msg.FOUNDTREASURE, p.collide(treasure));
        assertEquals(Msg.GAMEOVER, p.collide(enemy));
        assertEquals(Msg.LEVELUP, p.collide(exit));
    }

    @Test
    public void EnemyCollidetest(){
        Player p = new Player ("player");
        Treasure treasure = new Treasure();
        Enemy enemy = new Enemy();
        Exit exit = new Exit();

        assertEquals(Msg.TREASUREEATEN, enemy.collide(treasure));
        assertEquals(Msg.GAMEOVER, enemy.collide(p));
        assertEquals(Msg.LOCKED, enemy.collide(exit));
        assertEquals(Msg.NONE, enemy.collide(null));
    }
}

