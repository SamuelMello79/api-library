package dev.mello.api_library.api.dtos;

import lombok.*;

import java.time.LocalDate;

@Builder
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookDTORequest {
    private String title;
    private String description;
    private LocalDate publicationDate;
    private LocalDate expositionDate;
}
