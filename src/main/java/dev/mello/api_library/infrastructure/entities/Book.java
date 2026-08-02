package dev.mello.api_library.infrastructure.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Builder
@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, length = 155)
    private String title;

    @Column(name = "description", length = 240)
    private String description;

    @Column(name = "publication_date")
    private LocalDate publicationDate;

    @Column(name = "exposition_date")
    private LocalDate expositionDate;

    @ManyToMany(mappedBy = "books")
    @Column(name = "authors")
    Set<Author> authors;
}
