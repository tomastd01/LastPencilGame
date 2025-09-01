package lastpencil.model;

public class Player {
    private final String name;

    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int move(int pencilsLeft) {
        return 0;
    }
}
