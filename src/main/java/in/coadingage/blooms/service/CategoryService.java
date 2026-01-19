package in.coadingage.blooms.service;

import in.coadingage.blooms.dto.CategoryRequest;
import in.coadingage.blooms.dto.CategoryResponse;
import in.coadingage.blooms.dto.SubCategoryDetail;

import java.util.List;

public interface CategoryService {

    void createCategory(CategoryRequest request);
    CategoryResponse getCategoryById(String categoryId);
    List<CategoryResponse> getAllCategories();
    Boolean deleteCategory(String categoryId);
    CategoryResponse updateCategory(CategoryRequest request);

    List<SubCategoryDetail> getSubCategoriesByCategoryId(String categoryId);

}
