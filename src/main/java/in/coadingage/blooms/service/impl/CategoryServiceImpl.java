package in.coadingage.blooms.service.impl;

import in.coadingage.blooms.dto.CategoryRequest;
import in.coadingage.blooms.dto.CategoryResponse;
import in.coadingage.blooms.dto.SubCategoryDetail;
import in.coadingage.blooms.models.Category;
import in.coadingage.blooms.models.Status;
import in.coadingage.blooms.repository.CategoryRepository;
import in.coadingage.blooms.service.CategoryService;
import in.coadingage.blooms.utils.RandomIdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public void createCategory(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.getTitle());
        category.setImageUrl(request.getImageUrl());
        category.setDescription(request.getDesc());
        category.setCreatedBy(request.getCreatedById());
        category.setActive(true);
        category.setStatus(Status.PUBLISHED.getDisplayName());
        category.setCreateDTTM(LocalDateTime.now());
        category.setId(RandomIdUtils.generateRandomId(10));

        categoryRepository.save(category);
    }

    @Override
    public CategoryResponse getCategoryById(String categoryId) {
        Optional<CategoryResponse> response = categoryRepository.findById(categoryId)
                .map(category -> {
                    CategoryResponse categoryResponse = new CategoryResponse();
                    categoryResponse.setId(category.getId());
                    categoryResponse.setTitle(category.getName());
                    categoryResponse.setDesc(category.getDescription());
                    categoryResponse.setImageUrl(category.getImageUrl());
                    return categoryResponse;
                });

        return response.orElse(null);
    }

    @Override
    public List<CategoryResponse> getAllCategories() {
        List<Category> categories = categoryRepository.findByActiveTrue();
        return categories.stream().map(category -> {
            CategoryResponse categoryResponse = new CategoryResponse();
            categoryResponse.setId(category.getId());
            categoryResponse.setTitle(category.getName());
            categoryResponse.setDesc(category.getDescription());
            categoryResponse.setImageUrl(category.getImageUrl());
            return categoryResponse;
        }).toList();
    }

    @Override
    public Boolean deleteCategory(String categoryId) {
        Optional<Category> categoryOpt = categoryRepository.findById(categoryId);
        if (categoryOpt.isPresent()) {
            Category category = categoryOpt.get();
            category.setActive(false);
            categoryRepository.save(category);
            return true;
        }
        return false;
    }

    @Override
    public CategoryResponse updateCategory(CategoryRequest request) {
        Optional<Category> categoryOpt = categoryRepository.findById(request.getId());
        if (categoryOpt.isPresent()) {
            Category category = categoryOpt.get();
            category.setName(request.getTitle());
            category.setImageUrl(request.getImageUrl());
            category.setDescription(request.getDesc());
            category.setCreatedBy(request.getCreatedById());

            categoryRepository.save(category);

            CategoryResponse categoryResponse = new CategoryResponse();
            categoryResponse.setTitle(category.getName());
            categoryResponse.setDesc(category.getDescription());
            categoryResponse.setImageUrl(category.getImageUrl());
            return categoryResponse;
        }

        return null;
    }

    @Override
    public List<SubCategoryDetail> getSubCategoriesByCategoryId(String categoryId) {
        Optional<Category> categoryOpt = categoryRepository.findById(categoryId);
        if (categoryOpt.isPresent()) {
            Category category = categoryOpt.get();
            return category.getSubCategories().stream().map(subCategory -> {
                SubCategoryDetail detail = new SubCategoryDetail();
                detail.setName(subCategory.getName());
                return detail;
            }).toList();
        }
        return List.of();
    }


}
