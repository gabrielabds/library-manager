package com.gabriela.backend.services;

import com.gabriela.backend.models.entities.AuthorEntity;
import com.gabriela.backend.repositories.AuthorRepository;
import com.gabriela.backend.repositories.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public AuthorEntity create(AuthorEntity author) {
        author.setId(null);
        return authorRepository.save(author);
    }

    public AuthorEntity findById(Long id) {
        return authorRepository.findById(id).orElseThrow(() -> new RuntimeException("Author not found with id: " + id));
    }

    public List<AuthorEntity> findAll() {
        return authorRepository.findAll();
    }

    public AuthorEntity update(Long id, AuthorEntity author) {
        AuthorEntity existingAuthor = findById(id);
        existingAuthor.setName(author.getName());
        existingAuthor.setNationality(author.getNationality());
        existingAuthor.setBirthDate(author.getBirthDate());
        return authorRepository.save(existingAuthor);
    }

    // se o autor possuir livro cadastrado ele não pode ser deletado
    public void delete(Long id) {
        AuthorEntity existingAuthor = findById(id);
        if (bookRepository.existsByAuthor_Id(id)) {
            throw new IllegalStateException("Author cannot be deleted: there are books linked to them");
        }
        authorRepository.delete(existingAuthor);
    }
}
