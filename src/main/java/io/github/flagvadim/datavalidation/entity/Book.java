package io.github.flagvadim.datavalidation.entity;

import jakarta.persistence.*;
import lombok.*;

import static io.github.flagvadim.datavalidation.validation.ValidationConstraints.*;

@Entity
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, length = BOOK_TITLE_MAX_LENGTH)
    private String title;

    @Column(unique = true, nullable = false, length = BOOK_ISBN_MAX_LENGTH)
    private String isbn;

    @Column(length = BOOK_DESCRIPTION_MAX_LENGTH)
    private String description;

    @Column(nullable = false)
    private Integer publicationYear;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;
}