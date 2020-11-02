package by.babanin.scc.controller.converter;

public interface FormEntityConverter<Form, Entity> {
    Entity convertForm(Form form);

    Form convertEntity(Entity entity);
}
