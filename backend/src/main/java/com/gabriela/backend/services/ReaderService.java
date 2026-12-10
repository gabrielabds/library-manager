package com.gabriela.backend.services;

import com.gabriela.backend.models.entities.ReaderEntity;
import com.gabriela.backend.repositories.LoanRepository;
import com.gabriela.backend.repositories.ReaderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReaderService {

    private final ReaderRepository readerRepository;
    private final LoanRepository loanRepository;

    // regras: o email e o cpf não podem estar repetidos
    public ReaderEntity create(ReaderEntity reader) {
        reader.setId(null);

        // evita que leitor seja cadastrado como inativo
        reader.setActive(true);
        normalizeEmail(reader);

        if (readerRepository.existsByEmail(reader.getEmail())) {
            throw new IllegalStateException("Reader cannot be created: this email already exists");
        }
        if (readerRepository.existsByCpf(reader.getCpf())) {
            throw new IllegalStateException("Reader cannot be created: this CPF already exists");
        }
        return readerRepository.save(reader);
    }

    public ReaderEntity findById(Long id) {
        return readerRepository.findById(id).orElseThrow(() -> new RuntimeException("Reader not found with id: " + id));
    }

    public List<ReaderEntity> findAll() {
        return readerRepository.findAll();
    }

    public ReaderEntity update(Long id, ReaderEntity reader) {
        ReaderEntity existingReader = findById(id);
        normalizeEmail(reader);

        if (readerRepository.existsByEmailAndIdNot(reader.getEmail(), id)) {
            throw new IllegalStateException("Reader cannot be updated: this email already exists");
        }
        if (readerRepository.existsByCpfAndIdNot(reader.getCpf(), id)) {
            throw new IllegalStateException("Reader cannot be updated: this CPF already exists");
        }

        existingReader.setName(reader.getName());
        existingReader.setCpf(reader.getCpf());
        existingReader.setEmail(reader.getEmail());
        existingReader.setPhone(reader.getPhone());

        return readerRepository.save(existingReader);
    }

    // soft delete: o leitor é desativado em vez de apagado; não pode ter empréstimo ativo
    public void delete(Long id) {
        ReaderEntity existingReader = findById(id);

        if (loanRepository.existsByReader_IdAndReturnDateIsNull(id)) {
            throw new IllegalStateException("Reader cannot be deleted: there are active loans linked to them");
        }

        existingReader.setActive(false);
        readerRepository.save(existingReader);
    }

    // salva o email sempre em minúsculo e sem espaços
    private void normalizeEmail(ReaderEntity reader) {
        if (reader.getEmail() != null) {
            reader.setEmail(reader.getEmail().trim().toLowerCase());
        }
    }
}
