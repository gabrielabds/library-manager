package com.gabriela.backend.repositories;

import com.gabriela.backend.models.entities.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<BookEntity, Long> {

    // verifica se existe livro cadastrado com o id do autor informado
    boolean existsByAuthor_Id(Long authorId);
}
