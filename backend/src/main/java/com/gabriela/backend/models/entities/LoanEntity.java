package com.gabriela.backend.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "loans")
@Getter
@Setter
@NoArgsConstructor
public class LoanEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, name = "reader_id")
    private ReaderEntity reader;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, name = "exemplary_id")
    private ExemplaryEntity exemplary;

    // se não informada, usa hoje; no máximo 3 dias no passado
    @Column(nullable = false, updatable = false)
    private LocalDate loanDate;

    // data de vencimento é guardada em vez de calculada: se o prazo de empréstimo
    // mudar, os empréstimos já feitos mantêm o vencimento original
    @Column(nullable = false)
    private LocalDate dueDate;

    // data de devolução: permanece null e só é preenchida quando o leitor devolve o livro
    private LocalDate returnDate;
}
