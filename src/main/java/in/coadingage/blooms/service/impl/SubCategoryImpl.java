package in.coadingage.blooms.service.impl;

import in.coadingage.blooms.dto.SubCategoryRequest;
import in.coadingage.blooms.dto.SubCategoryResponse;
import in.coadingage.blooms.models.Status;
import in.coadingage.blooms.models.SubCategory;
import in.coadingage.blooms.repository.SubCategoryRepository;
import in.coadingage.blooms.service.SubCategoryService;
import in.coadingage.blooms.utils.RandomIdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class SubCategoryImpl implements SubCategoryService {

    @Autowired
    private SubCategoryRepository subCategoryRepository;

    @Override
    public void createSubCategory(SubCategoryRequest request) {
        RandomIdUtils randomIdUtils = new RandomIdUtils();

        SubCategory subCategory = new SubCategory();
        subCategory.setCategoryID(request.getCategoryID());
        subCategory.setName(request.getName());
        subCategory.setDescription(request.getDescription());
        subCategory.setCreatedBy(request.getCategoryID());
        subCategory.setStatus(Status.PUBLISHED.getDisplayName());
        subCategory.setActive(true);
        subCategory.setCreatedDTTM(LocalDateTime.now());
        subCategory.setId(randomIdUtils.generateRandomId(10));

        subCategoryRepository.save(subCategory);
    }

    @Override
    public Boolean deleteSubCategory(String subCategoryId) {
        if (!subCategoryRepository.findById(subCategoryId).isPresent()) {
            return false;
        }
        subCategoryRepository.deleteById(subCategoryId);
        return true;
    }

    @Override
    public SubCategoryResponse getSubCategoryById(String subCategoryId) {
        SubCategoryResponse response = new SubCategoryResponse();
        SubCategory subCategory = subCategoryRepository.findById(subCategoryId).orElse(null);
        if (subCategory != null) {
            response.setId(subCategory.getId());
            response.setName(subCategory.getName());
            response.setDescription(subCategory.getDescription());
            response.setCategoryID(subCategory.getCategoryID());
        }
        return response;
    }

    @Override
    public List<SubCategoryResponse> getAllSubCategories() {
        List<SubCategoryResponse> responses = subCategoryRepository.findAll().stream().map(subCategory -> {
            SubCategoryResponse response = new SubCategoryResponse();
            response.setId(subCategory.getId());
            response.setName(subCategory.getName());
            response.setDescription(subCategory.getDescription());
            response.setCategoryID(subCategory.getCategoryID());
            return response;
        }).toList();
        return responses;
    }

    @Override
    public SubCategoryResponse updateSubCategory(SubCategoryRequest request) {
        SubCategory subCategory = subCategoryRepository.findById(request.getId()).orElse(null);
        if (subCategory != null) {
            subCategory.setName(request.getName());
            subCategory.setDescription(request.getDescription());
            subCategory.setCategoryID(request.getCategoryID());
            subCategoryRepository.save(subCategory);

            SubCategoryResponse response = new SubCategoryResponse();
            response.setId(subCategory.getId());
            response.setName(subCategory.getName());
            response.setDescription(subCategory.getDescription());
            response.setCategoryID(subCategory.getCategoryID());
            return response;
        }
        return null;
    }
}
