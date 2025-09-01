package lastpencil.ui;

import lastpencil.model.Game;
import lastpencil.input.InputHandler;
import lastpencil.model.Player;
import lastpencil.exceptions.InvalidNameException;
import lastpencil.exceptions.NonPositiveInputException;
import lastpencil.exceptions.TooManyPencilsException;

public class UI {
    private Game game;
    private final InputHandler input = new InputHandler();

    public void start() {
        print(Messages.INFO_GAME_START);
        game = new Game(getNumOfPencils());

        print(Messages.INFO_FIRST_PLAYER);
        String firstPlayerName = getFirstPlayerName();
        Player firstPlayer = new Player(firstPlayerName);
        Player secondPlayer = new Player((firstPlayerName.equals("Jack") ? "John" : "Jack"));
        game.setPlayers(firstPlayer, secondPlayer);

        while (!game.isGameOver()) {
            printGame();
            printPlayerTurn();

            int move = getMove();
            game.applyMove(move);
        }
        printWinner();
    }

    private int getNumOfPencils() {
        while (true) {
            try {
                return input.askForNumOfPencils();
            } catch (NumberFormatException e) {
                print(Messages.ERROR_NOT_NUMERIC);
            } catch (NonPositiveInputException e) {
                print(Messages.ERROR_NOT_POSITIVE);
            }
        }
    }

    private String getFirstPlayerName() {
        while (true) {
            try {
                return input.askForFirstPlayerName();
            } catch (InvalidNameException e) {
                print(Messages.ERROR_INVALID_NAME);
            }
        }
    }

    private int getMove() {
        while (true) {
            try {
                return input.askForMove(game);
            } catch (TooManyPencilsException e) {
                print(Messages.ERROR_TOO_MANY_PENCILS);
            } catch (RuntimeException e) {
                print(Messages.ERROR_OUT_OF_RANGE);
            }
        }
    }

    public void print(Messages msg) {
        System.out.println(msg);
    }

    public void printPlayerTurn() {
        System.out.println(game.getNextPlayer().getName() + "'s turn!");
    }

    public void printWinner() {
        System.out.println(game.getCurrentPlayer().getName() + "'s winner!");
    }

    public void printGame() {
        System.out.println(game);
    }
}
