package by.babanin.scc.service.exception;

public class UserIdNotFoundException extends RuntimeException {
    public UserIdNotFoundException(Long id) {
        super(id + " id isn't found");
    }
}
