package by.babanin.scc.resource;

public abstract class AbstractResource implements Resource {

    private final String resource;

    protected AbstractResource(String resource) {
        this.resource = resource;
    }

    @Override
    public String get() {
        return resource;
    }

    @Override
    public String format(Object... args) {
        return String.format(resource, args);
    }
}
