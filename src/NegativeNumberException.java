public class NegativeNumberException extends RuntimeException {

    private int errorN;
    public NegativeNumberException(String message , int errorN) {

        super(message);
        this.errorN = errorN;
    }

    public NegativeNumberException(String message) {

        super(message);
    }

    public int geterrorN() {
        return errorN;
    }
}
