package ru.aks.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.aks.library.entity.Category;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findAllByOrderByNameAsc();
}
