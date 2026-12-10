package kh.edu.istad.m2restapi.mapper;

import kh.edu.istad.m2restapi.dto.CategoryResponse;
import kh.edu.istad.m2restapi.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponse mapCategoryToCategoryResponse(Category category);
}
