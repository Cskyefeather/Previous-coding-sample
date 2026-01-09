public class Player extends Piece{
    int score;
    public Player(String character) {
        super('\u2654');
        score = 0;
    }

    /**

     * If the player eats the Treasure, its score goes up.
     * Also, it will return value
     * Otherwise, it will return some string from the Msg database for the result.
     */

    public Msg collide(Piece p){

        if (p instanceof Treasure){
            Treasure t = (Treasure) p;
            score += t.value;
            return Msg.FOUNDTREASURE;
        }

        if (p instanceof Enemy){
            return Msg.GAMEOVER;
        }

        if (p instanceof Exit){
            return Msg.LEVELUP;
        }

        return Msg.NONE;
    }


}
