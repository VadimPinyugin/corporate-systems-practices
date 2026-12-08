package ru.aks.library.service;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.aks.library.entity.Book;
import ru.aks.library.entity.Category;
import ru.aks.library.audit.ChangeOperation;
import ru.aks.library.audit.EntityChangeEvent;
import ru.aks.library.repository.BookRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final CategoryService categoryService;
    private final ApplicationEventPublisher eventPublisher;

    public BookServiceImpl(BookRepository bookRepository, CategoryService categoryService,
                           ApplicationEventPublisher eventPublisher) {
        this.bookRepository = bookRepository;
        this.categoryService = categoryService;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public List<Book> findAll() {
        return bookRepository.findAllWithCategory();
    }

    @Override
    public Book findById(Long id) {
        return bookRepository.findByIdWithCategory(id)
                .orElseThrow(() -> new NotFoundException("Книга не найдена"));
    }

    @Override
    @Transactional
    public Book save(Book book, Long categoryId) {
        ChangeOperation operation = book.getId() == null ? ChangeOperation.CREATE : ChangeOperation.UPDATE;
        Category category = categoryService.findById(categoryId);
        book.setCategory(category);
        Book saved = bookRepository.save(book);
        eventPublisher.publishEvent(EntityChangeEvent.book(operation, saved));
        return saved;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Book book = findById(id);
        eventPublisher.publishEvent(EntityChangeEvent.book(ChangeOperation.DELETE, book));
        bookRepository.delete(book);
    }
}
