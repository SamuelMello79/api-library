package dev.mello.api_library.infrastructure.mappers;

import dev.mello.api_library.api.dtos.AuthorDTORequest;
import dev.mello.api_library.api.dtos.AuthorDTOResponse;
import dev.mello.api_library.infrastructure.entities.Author;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    Author toEntity(AuthorDTORequest request);
    AuthorDTOResponse toDTO(Author entity);
}
