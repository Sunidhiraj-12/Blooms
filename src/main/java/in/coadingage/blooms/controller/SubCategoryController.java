package in.coadingage.blooms.controller;

import in.coadingage.blooms.Database;
import in.coadingage.blooms.dto.CategoryRequest;
import in.coadingage.blooms.dto.SubCategoryRequest;
import in.coadingage.blooms.dto.SubCategoryResponse;
import in.coadingage.blooms.models.Category;
import in.coadingage.blooms.models.Status;
import in.coadingage.blooms.models.SubCategory;
import in.coadingage.blooms.repository.SubCategoryRepository;
import in.coadingage.blooms.service.impl.SubCategoryImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/subcategory")
public class SubCategoryController {

    @Autowired
    private SubCategoryImpl subCategoryService;

    @PostMapping
    public void createSubCategory(SubCategoryRequest request){
        subCategoryService.createSubCategory(request);
    }

    @GetMapping
    public SubCategoryResponse getSubCategoryById(@RequestParam String subCategoryId){
        return subCategoryService.getSubCategoryById(subCategoryId);
    }

    @GetMapping("/all")
    public List<SubCategoryResponse> getSubCategories(){
        return subCategoryService.getAllSubCategories();
    }

    @DeleteMapping
    public boolean deleteSubCategory(@RequestParam String subCategoryId){
        return subCategoryService.deleteSubCategory(subCategoryId);
    }

    @PutMapping
    public SubCategoryResponse updateSubCategory(@RequestBody SubCategoryRequest subCategoryRequest){
        return subCategoryService.updateSubCategory(subCategoryRequest);
    }



//    List<SubCategory> subCategories = new ArrayList<>();

//    @Autowired
//    private SubCategoryRepository subCategoryRepository;
//
//    @PostMapping
//    public void createSubCategory(SubCategoryRequest subCategoryRequest){
//        SubCategory subCategory = new SubCategory();
//
//        subCategory.setName(subCategoryRequest.getName());
//        subCategory.setCategoryID(subCategoryRequest.getCategoryID());
//        subCategory.setDescription(subCategoryRequest.getDescription());
//
//        subCategory.setStatus(Status.PUBLISHED.getDisplayName());
//        subCategory.setId(String.valueOf(System.currentTimeMillis()));
//
//        subCategory.setCreatedBy("ADMIN");
//        subCategory.setActive(true);
//        subCategory.setCreatedDTTM(LocalDateTime.now());
////
////        Database database = Database.getInstance();
////        database.getSubCategoryList().add(subCategory);
////        System.out.println(database.getSubCategoryList().size());
//
//        subCategoryRepository.save(subCategory);
//    }
//
//    @GetMapping
//    public SubCategoryResponse getSubCategoryById(String subCategoryId){
////        return Database.getInstance().getSubCategoryList().stream().filter(it -> it.getId().equals(subCategoryId)).findFirst().map(it -> SubCategoryResponse.builder().categoryID("" + it.getCategoryID()).desc(it.getDescription()).title(it.getName()).build()).orElseThrow(()-> new RuntimeException("SubCategory not found"));
////        return subCategoryRepository.findById(subCategoryId).map(it -> SubCategoryResponse.builder()
////                        .categoryID("" + it.getCategoryID())
////                        .desc(it.getDescription())
////                        .title(it.getName())
////                        .id(it.getId())
////                        .build())
////                .orElseThrow(() -> new RuntimeException("SubCategory not found"));
//        return subCategoryRepository.findById(subCategoryId)
//                .map(it -> SubCategoryResponse.builder()
//                        .id(it.getId())
//                        .name(it.getName())
//                        .description(it.getDescription())
//                        .categoryID("" + it.getCategoryID())
//                        .build()   // 🔥 THIS WAS MISSING
//                )
//                .orElseThrow(() -> new RuntimeException("SubCategory not found"));
//
//
//    }
//
//    @GetMapping("/all")
//    public List<SubCategoryResponse> getSubCategories(){
////        return Database.getInstance().getSubCategoryList().stream().map(it -> SubCategoryResponse.builder()
////                .desc(it.getDescription())
////                .title(it.getName()).id(it.getId())
////                .build()).toList();
//
//        List<SubCategory> subCategoryList = subCategoryRepository.findAll();
//        List<SubCategoryResponse> responseList = new ArrayList<>();
//
//        for (SubCategory subCategory : subCategoryList){
//            SubCategoryResponse subCategoryResponse = new SubCategoryResponse();
//            subCategoryResponse.setId(subCategory.getId());
//            subCategoryResponse.setName(subCategory.getName());
//            subCategoryResponse.setDescription(subCategory.getDescription());
//            subCategoryResponse.setCategoryID(subCategory.getCategoryID());
//
//            responseList.add(subCategoryResponse);
//        }
//        return responseList;
//    }
//
//    @DeleteMapping
//    public void deleteSubCategory(String subCategoryId){
////        Database.getInstance().getSubCategoryList()
////                .stream()
////                .filter(it -> it.getId().equals(subCategoryId)).findFirst().ifPresent(it -> {
////                    it.setActive(false);
////                });
//
//        subCategoryRepository.findById(subCategoryId).ifPresent(it -> {
//            it.setActive(false);
//            subCategoryRepository.save(it);
//        });
//    }
//
//    @PutMapping
//    public SubCategoryResponse updateSubCategory(SubCategoryRequest subCategoryRequest){
//        SubCategoryResponse subCategoryResponse = new SubCategoryResponse();
//
//        if(subCategoryRequest.getId() == null){
//            return subCategoryResponse;
//        }
//
////        List<SubCategory> subCategoryList = Database.getInstance().getSubCategoryList();
//
//        List<SubCategory> subCategoryList = subCategoryRepository.findAll();
//        for (SubCategory subCategory : subCategoryList){
//            if(subCategory.getId().equals(subCategoryRequest.getId())){
//                subCategory.setName(subCategoryRequest.getName());
//                subCategory.setDescription(subCategoryRequest.getDescription());
//                subCategory.setCategoryID(subCategoryRequest.getCategoryID());
//
//                subCategoryResponse.setName(subCategoryRequest.getName());
//                subCategoryResponse.setDescription(subCategoryRequest.getDescription());
//                subCategoryResponse.setCategoryID(subCategoryRequest.getCategoryID());
//
//                return subCategoryResponse;
//            }
//        }
//        return subCategoryResponse;
//    }
}