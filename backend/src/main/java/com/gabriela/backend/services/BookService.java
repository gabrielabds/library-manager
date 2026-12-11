package com.gabriela.backend.services;

import com.gabriela.backend.models.entities.AuthorEntity;
import com.gabriela.backend.models.entities.BookEntity;
import com.gabriela.backend.repositories.BookRepository;
import com.gabriela.backend.repositories.ExemplaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;
    private final ExemplaryRepository exemplaryRepository;

    // regras: o autor precisa existir e o isbn, se informado, não pode estar repetido
    public BookEntity create(BookEntity book) {
        book.setId(null);
        AuthorEntity existingAuthor = findValidAuthor(book);
        normalizeIsbn(book);

        if (book.getIsbn() != null && bookRepository.existsByIsbn(book.getIsbn())) {
            throw new IllegalStateException("Book cannot be created: this ISBN already exists");
        }

        // substitui o autor "incompleto" (só com id) pelo autor completo do banco
        book.setAuthor(existingAuthor);
        return bookRepository.save(book);
    }

    public BookEntity findById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    public List<BookEntity> findAll() {
        return bookRepository.findAll();
    }

    public BookEntity update(Long id, BookEntity book) {
        BookEntity existingBook = findById(id);

        AuthorEntity existingAuthor = findValidAuthor(book);
        normalizeIsbn(book);

        if (book.getIsbn() != null && bookRepository.existsByIsbnAndIdNot(book.getIsbn(), id)) {
            throw new IllegalStateException("Book cannot be updated: this ISBN already exists");
        }

        existingBook.setTitle(book.getTitle());
        existingBook.setPublicationYear(book.getPublicationYear());
        existingBook.setDescription(book.getDescription());
        existingBook.setIsbn(book.getIsbn());
        existingBook.setGenre(book.getGenre());

        // atualiza o autor do livro com base no autor que foi verificado anteriormente
        existingBook.setAuthor(existingAuthor);

        return bookRepository.save(existingBook);
    }

    // se o livro possuir exemplares (ativos ou inativos) ele não pode ser deletado
    public void delete(Long id) {
        BookEntity existingBook = findById(id);

        if (exemplaryRepository.existsByBook_Id(id)) {
            throw new IllegalStateException("Book cannot be deleted: there are exemplaries linked to it");
        }
        bookRepository.delete(existingBook);
    }

    // reaproveita a validação de "autor não encontrado" que já existe no findById do AuthorService
    private AuthorEntity findValidAuthor(BookEntity book) {
        Long authorId = Optional.ofNullable(book.getAuthor())
                .map(author -> author.getId())
                .orElseThrow(() -> new IllegalArgumentException("Author id is required"));
        return authorService.findById(authorId);
    }

    // isbn em branco vira null: o Postgres não considera null repetido no unique, mas "" sim
    private void normalizeIsbn(BookEntity book) {
        if (book.getIsbn() != null) {
            String isbn = book.getIsbn().trim();
            book.setIsbn(isbn.isEmpty() ? null : isbn);
        }
    }
}

