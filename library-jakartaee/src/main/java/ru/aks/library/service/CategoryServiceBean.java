package ru.aks.library.service;

import jakarta.ejb.Local;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import ru.aks.library.entity.Category;

import java.util.List;

@Stateless
@Local(CategoryService.class)
public class CategoryServiceBean implements CategoryService {
    @PersistenceContext(unitName = "libraryPU")
    private EntityManager entityManager;

    @Override
    public List<Category> findAll() {
        return entityManager.createQuery("SELECT c FROM Category c ORDER BY c.name", Category.class)
                .getResultList();
    }

    @Override
    public Category findById(Long id) {
        Category category = entityManager.find(Category.class, id);
        if (category == null) {
            throw new EntityNotFoundException("Категория не найдена");
        }
        return category;
    }

    @Override
    public Category create(String name, String description) {
        Category category = new Category();
        category.setName(name);
        category.setDescription(description);
        entityManager.persist(category);
        return category;
    }

    @Override
    public Category update(Long id, String name, String description) {
        Category category = findById(id);
        category.setName(name);
        category.setDescription(description);
        return category;
    }

    @Override
    public void delete(Long id) {
        Category category = findById(id);
        Long booksCount = entityManager.createQuery(
                        "SELECT COUNT(b) FROM Book b WHERE b.category.id = :categoryId", Long.class)
                .setParameter("categoryId", id)
                .getSingleResult();
        if (booksCount > 0) {
            throw new CategoryInUseException();
        }
        entityManager.remove(category);
    }
}
