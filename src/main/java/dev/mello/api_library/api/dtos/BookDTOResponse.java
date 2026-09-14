package dev.mello.api_library.api.dtos;

import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Builder
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookDTOResponse {
    private Long id;
    private String title;
    private String description;
    private LocalDate publicationDate;
    private LocalDate expositionDate;
    private Set<AuthorDTOResponse> authors;
}
