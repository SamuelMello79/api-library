package dev.mello.api_library.infrastructure.repository;

import dev.mello.api_library.infrastructure.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
