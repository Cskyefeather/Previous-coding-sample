import java.util.Scanner;

public class Dungeon {

    Board b;
    int totalScore = 0;
    int highScore = 0;
    Scanner s = new Scanner(System.in);

    /**
     * @ param level: there should be level + 1 enemies
     * @ param size: create the size of the board as the player wants, ranging from 3 - 10
     * @ return get an integer. If game is over, return -1; if not, return 1.
     * In the play method,  if we see game is not over, we level up.
     */

    public int init(int level, int size) {
        b = new Board(size);
        Coord myCoord = new Coord(size - 1, size - 1);
        b.setPlayer(myCoord);
        b.setTreasure(5);       //we will have 5 treasure
        b.setEnemies(level + 1);        // and 2 enemies when initialized
        b.setExit();
        boolean turn = true;
        while (turn) {

            System.out.println(b);

            Msg result = playerTurn();

            if(result == Msg.FOUNDTREASURE){
                totalScore += b.player.score;
                b.player.score = 0;
            }


            if (result == Msg.GAMEOVER) {
                break;
            }

            if (result == Msg.LEVELUP) {
                return 1;

            }

            if (result == Msg.LOCKED) {
                System.out.println("Invalid input. You can't move this way.");
            }


            String enemyCall = b.moveEnemies();

            if (enemyCall.equals("GAMEOVER")) {
                System.out.println(b);
                break;
            }


        }
        return -1;

    }




    /**
     * create the board
     * allow the character move up and down by the scanner.
     * if game over, calculate the score and renew/not renew the highest score.
     * If not, create an upper level board with more enemies.
     *
     */
    public void play() {
        int size = 0;
        int level = 1;
        System.out.println("Hello, welcome to Dungeon! ");
        System.out.println("When the game is started, use AWSD to move left, up, down, right.");
        System.out.println("Now, Please name your character:");

        String name = s.nextLine();

        boolean play = true;
        while (play) {
            System.out.println();
            System.out.println("What size of the board do you want to play? ");
            System.out.println("It should be between 3 and 10 (3 and 10 is allowed).");
            System.out.println("Now, pass in your number.");

            boolean validInput = false;
            while (!validInput) {
                try {
                    int input = Integer.parseInt(s.nextLine());
                    if (input >= 3 && input <= 10) {
                        validInput = true;
                        size = input;
                    } else {
                        System.out.println("Please enter a number between 3 and 10");
                    }
                } catch (Exception e) {
                    System.out.println("Invalid input, please try again.");
                }
            }



            int gameover = init(level, size);       // get the integer to state whether the game is over
            boolean playing = true;
            while (playing) {
                if (gameover == 1) {                // game is not over yet
                    level += 1;
                    if (level + 7 >= size * size) {
                        System.out.println("Oops. You reached the highest level.");
                        level = 1;
                        playing = false;
                    } else {
                        System.out.println("Now, your total score is " + totalScore + ".");
                        System.out.println("Let's move onto level " + level + "!");
                        gameover = init(level, size);       // level up!
                    }

                }
                if (gameover == -1) {               // game is over
                    System.out.println("The round is ended. You lose at level " + level + ".");
                    System.out.println("Your score is " + totalScore + ". ");
                    System.out.println("Your previous highest score is " + highScore + ". ");
                    level = 1;
                    playing = false;
                }

            }
            if (totalScore > highScore) {
                highScore = totalScore;
                totalScore = 0;
                System.out.println("Congratulations! You break the record.");
                System.out.println("Now the highest score is " + highScore + " points.");
            } else {
                totalScore = 0;
            }

            System.out.println();
            System.out.println("Wanna QUIT? Type quit to exit the game, other keys to proceed.");
            String order = s.nextLine();
            if (order.toLowerCase().equals("quit")) {
                System.out.println("Goodbye, " + name + ". Have a wonderful day.");
                System.out.println("Your highest score is " + highScore + ".");
                break;
            }

        }
    }


    /**
     * @ Return Keys
     * I create another ENUM for keys
     * Only aswd can be translated into left, down, up, right in enum
     * Otherwise, it will return others.
     */

    public Keys read() {
        String input = s.nextLine();

        Keys output = switch (input) {
            case "a", "A" -> Keys.LEFT;
            case "w", "W" -> Keys.UP;
            case "d", "D" -> Keys.RIGHT;
            case "s", "S" -> Keys.DOWN;
            default -> Keys.OTHER;
        };

        return output;
    }


    /**
     * @ Return Msg
     * It helps the play method respond to what's going on
     */

    public Msg playerTurn() {
        Keys output = read();
        Msg result = null;

        switch (output) {
            case Keys.LEFT -> result = b.movePlayer(Keys.LEFT.row, Keys.LEFT.col);
            case Keys.UP -> result = b.movePlayer(Keys.UP.row, Keys.UP.col);
            case Keys.RIGHT -> result = b.movePlayer(Keys.RIGHT.row, Keys.RIGHT.col);
            case Keys.DOWN -> result = b.movePlayer(Keys.DOWN.row, Keys.DOWN.col);
            case Keys.OTHER -> result = Msg.LOCKED;

        }

        return result;

    }
}



