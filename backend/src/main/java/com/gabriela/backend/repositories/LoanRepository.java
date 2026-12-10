package com.gabriela.backend.repositories;

import com.gabriela.backend.models.entities.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepository extends JpaRepository<LoanEntity, Long> {
    // conte os empréstimos ativos onde o leitor é X e a data de devolução está vazia
    long countByReader_IdAndReturnDateIsNull(Long readerId);

    // verifica se existe empréstimo (ativo ou já devolvido) com o id do livro informado
    boolean existsByBook_Id(Long bookId);

    // verifica se o leitor possui algum empréstimo ativo (ainda não devolvido)
    boolean existsByReader_IdAndReturnDateIsNull(Long readerId);
}
