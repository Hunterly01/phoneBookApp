package Exceptions;

public class EmptyContactException extends PhonebookAppException{
    public EmptyContactException(String message) {
        super(message);
    }
}
