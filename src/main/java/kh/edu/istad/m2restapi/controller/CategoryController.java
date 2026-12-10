package kh.edu.istad.m2restapi.controller;

import kh.edu.istad.m2restapi.dto.CategoryIconUpdateRequest;
import kh.edu.istad.m2restapi.dto.CategoryResponse;
import kh.edu.istad.m2restapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{id}/icon")
    public void updateCategoryIcon(
            @PathVariable Integer id,
            @RequestBody CategoryIconUpdateRequest categoryIconUpdateRequest
    ) {
        categoryService.updateCategoryIcon(id, categoryIconUpdateRequest);
    }

    @GetMapping("/filter")
    public List<CategoryResponse> filterCategories(
            @RequestParam(required = false, defaultValue = "") String name,
            @RequestParam(required = false, defaultValue = "ASC") Sort.Direction direction,
            @RequestParam(required = false, defaultValue = "id") String sortBy
    ) {
        return categoryService.filterCategories(name, direction, sortBy);
    }
}
