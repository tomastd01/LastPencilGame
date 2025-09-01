package lastpencil.ui;

public enum Messages {
    INFO_GAME_START("How many pencils would you like to use:"),
    INFO_FIRST_PLAYER("Who will be the first (John, Jack):"),

    ERROR_TOO_MANY_PENCILS("Too many pencils!"),
    ERROR_NOT_POSITIVE("The number of pencils should be positive"),
    ERROR_NOT_NUMERIC("The number of pencils should be numeric"),
    ERROR_INVALID_NAME("Choose between 'John' and 'Jack'"),
    ERROR_OUT_OF_RANGE("Possible values: '1', '2' or '3'");

    private final String msg;

    Messages(String message) {
        msg = message;
    }

    @Override
    public String toString() {
        return msg;
    }
}
