package kh.edu.istad.m2restapi.service;

import kh.edu.istad.m2restapi.dto.CategoryIconUpdateRequest;
import kh.edu.istad.m2restapi.dto.CategoryResponse;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface CategoryService {

    void updateCategoryIcon(Integer id, CategoryIconUpdateRequest categoryIconUpdateRequest);

    List<CategoryResponse> filterCategories(String name, Sort.Direction direction, String sortBy);
}
