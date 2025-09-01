package lastpencil.input;

import lastpencil.exceptions.InputOutOfRangeException;
import lastpencil.exceptions.InvalidNameException;
import lastpencil.exceptions.NonPositiveInputException;
import lastpencil.exceptions.TooManyPencilsException;
import lastpencil.model.Game;

import java.util.Scanner;

public class InputHandler {
    private final Scanner scanner = new Scanner(System.in);

    public int askForNumOfPencils() {
        String input = scanner.nextLine();
        int numOfPencils = Integer.parseInt(input);
        if (numOfPencils <= 0) {
            throw new NonPositiveInputException();
        }
        return numOfPencils;
    }

    public String askForFirstPlayerName() {
        String input = scanner.nextLine();
        if (input.equals("Jack") || input.equals("John")) {
            return input;
        }
        throw new InvalidNameException();
    }

    public int askForMove(Game game) {
        String input = scanner.nextLine();
        int move = Integer.parseInt(input);
        if (move < 1 || move > 3) throw new InputOutOfRangeException();
        if( game.getPencils() < move) throw new TooManyPencilsException();
        return move;
    }
}
