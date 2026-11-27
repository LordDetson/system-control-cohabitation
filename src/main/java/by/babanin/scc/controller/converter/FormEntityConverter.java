package by.babanin.scc.controller.converter;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public interface FormEntityConverter<Dto, Entity> {

    Entity convertToEntity(Dto dto);

    List<Entity> convertToEntityList(Collection<Dto> dtos);

    Set<Entity> convertToEntitySet(Collection<Dto> dtos);

    Stream<Entity> convertToEntityStream(Collection<Dto> dtos);

    Dto convertToDto(Entity entity);

    List<Dto> convertToDtoList(Collection<Entity> entities);

    Set<Dto> convertToDtoSet(Collection<Entity> entities);

    Stream<Dto> convertToDtoStream(Collection<Entity> entities);
}
