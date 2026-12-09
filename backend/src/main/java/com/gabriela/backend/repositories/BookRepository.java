package com.gabriela.backend.repositories;

import com.gabriela.backend.models.entities.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<BookEntity, Long> {

    // verifica se existe livro cadastrado com o id do autor informado
    boolean existsByAuthor_Id(Long authorId);

    // verifica se existe livro cadastrado com o isbn informado
    boolean existsByIsbn(String isbn);

    // verifica se existe outro livro (com id diferente do informado) com o mesmo isbn
    boolean existsByIsbnAndIdNot(String isbn, Long id);
}
