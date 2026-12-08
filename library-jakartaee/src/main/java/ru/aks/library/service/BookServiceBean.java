package ru.aks.library.service;

import jakarta.ejb.EJB;
import jakarta.ejb.Local;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import ru.aks.library.entity.Book;
import ru.aks.library.entity.Category;

import java.util.List;

@Stateless
@Local(BookService.class)
public class BookServiceBean implements BookService {
    @PersistenceContext(unitName = "libraryPU")
    private EntityManager entityManager;

    @EJB
    private CategoryService categoryService;

    @Override
    public List<Book> findAll() {
        return entityManager.createQuery(
                        "SELECT b FROM Book b JOIN FETCH b.category ORDER BY b.title", Book.class)
                .getResultList();
    }

    @Override
    public Book findById(Long id) {
        List<Book> books = entityManager.createQuery(
                        "SELECT b FROM Book b JOIN FETCH b.category WHERE b.id = :id", Book.class)
                .setParameter("id", id)
                .getResultList();
        if (books.isEmpty()) {
            throw new EntityNotFoundException("Книга не найдена");
        }
        return books.getFirst();
    }

    @Override
    public Book create(String title, String authorName, String isbn, Integer publishedYear, Long categoryId) {
        Book book = new Book();
        apply(book, title, authorName, isbn, publishedYear, categoryId);
        entityManager.persist(book);
        return book;
    }

    @Override
    public Book update(Long id, String title, String authorName, String isbn, Integer publishedYear, Long categoryId) {
        Book book = findById(id);
        apply(book, title, authorName, isbn, publishedYear, categoryId);
        return book;
    }

    @Override
    public void delete(Long id) {
        entityManager.remove(findById(id));
    }

    private void apply(Book book, String title, String authorName, String isbn,
                       Integer publishedYear, Long categoryId) {
        Category category = categoryService.findById(categoryId);
        book.setTitle(title);
        book.setAuthorName(authorName);
        book.setIsbn(isbn);
        book.setPublishedYear(publishedYear);
        book.setCategory(category);
    }
}
