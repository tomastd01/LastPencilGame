package lastpencil.model;

public class Game {
    private final StringBuilder pencils = new StringBuilder();
    private final Player[] players = new Player[2];
    private int currentPlayerIndex = 1;

    public Game(int numOfPencils) {
        pencils.append("|".repeat(numOfPencils));
    }

    public boolean isGameOver() {
        return pencils.isEmpty();
    }

    public void applyMove(int n) {
        int start = pencils.length() - n;
        pencils.delete(start, pencils.length());
    }

    public Player getCurrentPlayer() {
        return players[currentPlayerIndex];
    }

    public Player getNextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.length;
        return players[currentPlayerIndex];
    }

    public void setPlayers(Player p1, Player p2) {
        players[0] = p1;
        players[1] = p2;
    }

    public int getPencils() {
        return pencils.length();
    }

    @Override
    public String toString() {
        return pencils.toString();
    }
}
