package ru.aks.library.service;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.aks.library.entity.Category;
import ru.aks.library.audit.ChangeOperation;
import ru.aks.library.audit.EntityChangeEvent;
import ru.aks.library.repository.BookRepository;
import ru.aks.library.repository.CategoryRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final BookRepository bookRepository;
    private final ApplicationEventPublisher eventPublisher;

    public CategoryServiceImpl(CategoryRepository categoryRepository, BookRepository bookRepository,
                               ApplicationEventPublisher eventPublisher) {
        this.categoryRepository = categoryRepository;
        this.bookRepository = bookRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAllByOrderByNameAsc();
    }

    @Override
    public Category findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Категория не найдена"));
    }

    @Override
    @Transactional
    public Category save(Category category) {
        ChangeOperation operation = category.getId() == null ? ChangeOperation.CREATE : ChangeOperation.UPDATE;
        Category saved = categoryRepository.save(category);
        eventPublisher.publishEvent(EntityChangeEvent.category(operation, saved));
        return saved;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Category category = findById(id);
        if (bookRepository.countByCategoryId(id) > 0) {
            throw new CategoryInUseException();
        }
        eventPublisher.publishEvent(EntityChangeEvent.category(ChangeOperation.DELETE, category));
        categoryRepository.delete(category);
    }
}
