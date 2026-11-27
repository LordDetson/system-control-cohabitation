package by.babanin.scc.resource;

public class UserResource extends AbstractResource {

    public static final UserResource ENTER_USERNAME = new UserResource("Enter the username of the searched user.");
    public static final UserResource NOT_FOUND = new UserResource("User named '%s' not found.");

    protected UserResource(String resource) {
        super(resource);
    }
}
