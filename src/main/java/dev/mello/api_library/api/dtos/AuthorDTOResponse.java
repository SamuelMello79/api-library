package dev.mello.api_library.api.dtos;

import dev.mello.api_library.infrastructure.enums.Gender;
import lombok.*;

import java.time.LocalDate;

@Builder
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuthorDTOResponse {
    private Long id;
    private String name;
    private Gender gender;
    private String email;
    private LocalDate birthDay;
    private String country;
    private String document;
}
