package by.babanin.scc.resource;

public interface Resource {

    String get();

    String format(Object... args);
}
