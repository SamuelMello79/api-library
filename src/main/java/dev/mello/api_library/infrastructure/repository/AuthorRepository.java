package dev.mello.api_library.infrastructure.repository;

import dev.mello.api_library.infrastructure.entities.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
