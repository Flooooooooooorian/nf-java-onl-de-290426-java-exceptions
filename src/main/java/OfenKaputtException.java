public class OfenKaputtException extends RuntimeException {

    public OfenKaputtException(String message) {
        super(message);
    }

    public OfenKaputtException(String message, Exception e) {
        super(message, e);
    }
}
