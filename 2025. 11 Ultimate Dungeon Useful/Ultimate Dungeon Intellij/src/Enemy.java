public class Enemy extends Piece{
    public Enemy()
    {
        super('\u2623');
    }



    /**
     *
     * @ Return Msg
     * Make sure that the enemy won't collide with each other
     * or collide with the exit
     */

    public Msg collide(Piece p){
        if (p instanceof Treasure){
            return Msg.TREASUREEATEN;
        }

        if (p instanceof Player){
            return Msg.GAMEOVER;
        }

        if (p instanceof Exit || p instanceof Enemy){
            return Msg.LOCKED;
        }

        return Msg.NONE;
    }


}
