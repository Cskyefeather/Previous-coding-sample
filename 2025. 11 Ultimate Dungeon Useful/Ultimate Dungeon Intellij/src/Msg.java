public enum Msg {
    GAMEOVER,
    FOUNDTREASURE,
    LEVELUP,
    TREASUREEATEN,
    LOCKED,
    NONE;


    /**
     * Besides all other Enum
     * I create LOCKED when something cannot be executed
     * So that we can avoid all kinds of exception (e.g invalid imput)
     * by creating a seperate case for message LOCKED
     */

    public String toString() {
        return
        switch (this) {
            case GAMEOVER ->  "It's game over, man!";
            case FOUNDTREASURE ->  "You found a treasure!";
            case LEVELUP -> "The level is over. Move on to the next!";
            case TREASUREEATEN ->"Oh no! The enemy ate the Treasure!";
            case LOCKED -> "I can't do anything";
            case NONE -> "";
        };
    }

}
