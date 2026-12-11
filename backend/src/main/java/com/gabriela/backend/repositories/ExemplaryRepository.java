package com.gabriela.backend.repositories;

import com.gabriela.backend.models.entities.ExemplaryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExemplaryRepository extends JpaRepository<ExemplaryEntity, Long> {

    // verifica se existe exemplares com o id do livro informado
    boolean existsByBook_Id(Long id);
}
