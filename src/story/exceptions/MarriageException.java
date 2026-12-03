package story.exceptions;

public class MarriageException extends Exception {

    public MarriageException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return "Marriage error: " + super.getMessage();
    }
}

