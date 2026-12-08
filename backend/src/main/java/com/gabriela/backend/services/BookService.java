package com.gabriela.backend.services;

import com.gabriela.backend.models.entities.AuthorEntity;
import com.gabriela.backend.models.entities.BookEntity;
import com.gabriela.backend.repositories.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    // reaproveita a validação de "autor não encontrado" que já existe no findById do AuthorService
    private final AuthorService authorService;

    // regra: um livro só pode ser cadastrado se o autor já existir
    public BookEntity create(BookEntity book) {
        Long authorId = book.getAuthor().getId();

        // lança exceção se o autor não existir, impedindo o cadastro do livro
        AuthorEntity existingAuthor = authorService.findById(authorId);

        // substitui o autor "incompleto" (só com id) pelo autor completo do banco
        book.setAuthor(existingAuthor);

        return bookRepository.save(book);

    }
}
