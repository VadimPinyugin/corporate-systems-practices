package ru.aks.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.aks.library.entity.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    @Query("SELECT b FROM Book b JOIN FETCH b.category ORDER BY b.title")
    List<Book> findAllWithCategory();

    @Query("SELECT b FROM Book b JOIN FETCH b.category WHERE b.id = :id")
    Optional<Book> findByIdWithCategory(Long id);

    long countByCategoryId(Long categoryId);
}
