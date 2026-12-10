package kh.edu.istad.b02_m2_restAPI;

import kh.edu.istad.b02_m2_restAPI.model.Category;
import kh.edu.istad.b02_m2_restAPI.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testFilterCategories() {
        String name = "nic";
        Sort sort = Sort.by(Sort.Direction.DESC, "id", "name");
        List<Category> categories = categoryRepository.filterCategories(name, sort);
        categories.forEach(category -> {
            IO.println("Category found: " + category.getId() + " - " + category.getName());
        });
    }
}