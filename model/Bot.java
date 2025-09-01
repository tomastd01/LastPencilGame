package lastpencil.model;

import java.util.Random;

public class Bot extends Player {

    public Bot(String name) {
        super(name);
    }

    public int move(int pencilsLeft) {
        if (pencilsLeft == 1) {
            return 1;
        }

        if(pencilsLeft % 4 == 0) {
            return 3;
        } else if(pencilsLeft % 4 == 3) {
            return 2;
        } else if(pencilsLeft % 4 == 2) {
            return 1;
        }

        return new Random().nextInt(2) + 1;
    }
}
