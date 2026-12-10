package kh.edu.istad.m2restapi.repository;

import kh.edu.istad.m2restapi.model.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    @Transactional
    @Modifying
    @Query("UPDATE Category c SET c.icon = :icon WHERE c.id = :id")
    void updateCategoryIcon(Integer id, String icon);

    @Query("SELECT c FROM Category c WHERE lower(c.name) LIKE %?#{[0].toLowerCase()}%")
    List<Category> filterCategories(String name, Sort sort);

    Integer id(Integer id);
}
