package com.gabriela.backend.models.entities;

import com.gabriela.backend.models.enums.BookGenre;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Year;
import java.util.List;

@Entity
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
public class BookEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    private Year publicationYear;

    @Column(length = 500)
    private String description;

    // isbn sem hifen possui 13 caracteres
    @Column(unique = true, length = 13)
    private String isbn;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BookGenre genre;

    // LAZY: o autor só é buscado no banco quando for acessado,
    // evitando consultas desnecessárias ao listar livros
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private AuthorEntity author;

    @OneToMany(mappedBy = "book")
    private List<ExemplaryEntity> exemplaries;
}
