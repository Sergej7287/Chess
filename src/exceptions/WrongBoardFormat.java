package exceptions;

public class WrongBoardFormat extends RuntimeException {
    public WrongBoardFormat(String message) {
        super(message);
    }
}
