package io.github.flagvadim.datavalidation.repository;

import io.github.flagvadim.datavalidation.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsByIsbn(String isbn);

    boolean existsByIsbnAndIdNot(String isbn, Long id);

    @Query("SELECT b FROM Book b WHERE " +
            "(:title IS NULL OR :title = '' OR LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
            "(:startYear IS NULL OR b.publicationYear >= :startYear) AND " +
            "(:endYear IS NULL OR b.publicationYear <= :endYear)")
    List<Book> searchBooks(
            @Param("title") String title,
            @Param("startYear") Integer startYear,
            @Param("endYear") Integer endYear
    );
}