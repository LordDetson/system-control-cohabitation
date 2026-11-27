package by.babanin.scc.service.exception;

public class UsernameAlreadyExistException extends RuntimeException {
    public UsernameAlreadyExistException(String username) {
        super(username + " username already exist");
    }
}
