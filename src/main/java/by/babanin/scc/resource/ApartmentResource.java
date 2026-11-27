package by.babanin.scc.resource;

public class ApartmentResource extends AbstractResource {

    public static final ApartmentResource HAS_NO_COHABITANTS = new ApartmentResource("The apartment has no cohabitants.");
    public static final ApartmentResource HAS_NO_ORDERS = new ApartmentResource("The apartment has no orders.");

    protected ApartmentResource(String resource) {
        super(resource);
    }
}
