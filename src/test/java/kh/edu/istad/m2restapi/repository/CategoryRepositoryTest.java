package kh.edu.istad.m2restapi.repository;

import kh.edu.istad.m2restapi.model.Category;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Sort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void TestUpdateCategoryIcon() {
        Integer id = 1;
        String icon = "electronics.png";
        categoryRepository.updateCategoryIcon(id, icon);
    }

    @Test
    void testFilterCategories() {
        String name = "nic";
        Sort sort = Sort.by(Sort.Direction.DESC, "id","name");
        List<Category> categories = categoryRepository.filterCategories(name, sort);
        categories.forEach(category -> {
            IO.println("Category found: " + category.getId() + "-" + category.getName());
        });
    }

}
