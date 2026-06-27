package com.menghor.springelearning.features.category;


import com.menghor.springelearning.features.category.dto.CategoryRequest;
import com.menghor.springelearning.features.category.dto.CategoryResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category categoryRequestToCategory(CategoryRequest categoryRequest);

    CategoryResponse categoryToCategoryResponse(Category category);

}
