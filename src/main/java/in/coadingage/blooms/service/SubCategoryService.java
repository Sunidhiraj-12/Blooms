package in.coadingage.blooms.service;

import in.coadingage.blooms.dto.SubCategoryRequest;
import in.coadingage.blooms.dto.SubCategoryResponse;

import java.util.List;

public interface SubCategoryService {
    void createSubCategory(SubCategoryRequest request);
    Boolean deleteSubCategory(String subCategoryId);
    SubCategoryResponse getSubCategoryById(String subCategoryId);
    List<SubCategoryResponse> getAllSubCategories();
    SubCategoryResponse updateSubCategory(SubCategoryRequest request);
}
