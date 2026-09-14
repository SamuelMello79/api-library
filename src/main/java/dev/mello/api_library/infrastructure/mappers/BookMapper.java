package dev.mello.api_library.infrastructure.mappers;

import dev.mello.api_library.api.dtos.BookDTORequest;
import dev.mello.api_library.api.dtos.BookDTOResponse;
import dev.mello.api_library.infrastructure.entities.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {
    Book toEntity(BookDTORequest request);
    BookDTOResponse toDTO(Book entity);
}
