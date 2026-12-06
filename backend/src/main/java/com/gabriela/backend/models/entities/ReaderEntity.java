package com.gabriela.backend.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "readers")
@Getter
@Setter
@NoArgsConstructor
public class ReaderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(unique = true, length = 11, nullable = false)
    private String cpf;

    @Column(unique = true, nullable = false)
    private String email;

    private String phone;

    // data de cadastro é gerada automaticamente e não pode ser alterada
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant registrationDate;

    // soft delete: ao remover um leitor, o registro não é apagado do banco.
    @Column(nullable = false)
    private boolean active = true;
}
