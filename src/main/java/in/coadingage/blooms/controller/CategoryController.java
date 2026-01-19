package in.coadingage.blooms.controller;

import in.coadingage.blooms.Database;
import in.coadingage.blooms.dto.CategoryRequest;
import in.coadingage.blooms.dto.CategoryResponse;
import in.coadingage.blooms.models.Category;
import in.coadingage.blooms.models.Status;
import in.coadingage.blooms.repository.CategoryRepository;
import in.coadingage.blooms.service.CategoryService;
import in.coadingage.blooms.service.impl.CategoryServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Autowired
    private CategoryServiceImpl categoryService;

    @PostMapping
    public void createCategory(@RequestBody CategoryRequest categoryRequest){
        categoryService.createCategory(categoryRequest);
    }

    @GetMapping
    public CategoryResponse getCategory(@RequestParam String categoryID){
        return categoryService.getCategoryById(categoryID);
    }

    @GetMapping("/all")
    public List<CategoryResponse> getCategories(){
        return categoryService.getAllCategories();
    }

    @DeleteMapping
    public boolean deleteCategory(@RequestParam String categoryID){
        return categoryService.deleteCategory(categoryID);
    }

    @PutMapping
    public CategoryResponse updateCategory(@RequestBody CategoryRequest categoryRequest){
        return categoryService.updateCategory(categoryRequest);
    }






    //public void createCategory , update, delete, get categoriyby ID
//    List<Category> categories = new ArrayList<>();

//    @Autowired
//    private CategoryRepository categoryRepository;
//
//    @PostMapping
//    public void createCategory(@RequestBody CategoryRequest categoryRequest){
//        Category category = new Category();
//
//        category.setName(categoryRequest.getTitle());
//        category.setDescription(categoryRequest.getDesc());
//        category.setImageUrl(categoryRequest.getImageUrl());
//
//        category.setStatus(Status.PUBLISHED.getDisplayName());
//        category.setId(String.valueOf(System.currentTimeMillis()));
//
//        category.setCreatedBy("ADMIN");
//
//        category.setActive(true);
//
//        category.setCreateDTTM(LocalDateTime.now());
//
//        Database database = Database.getInstance();
//
//        categoryRepository.save(category);
//
//        database.getcategoryList().add(category);
//    }
//






//
//    @GetMapping
//    public CategoryResponse getCategory(@RequestParam String categoryID){
////        List<Category> categoryList = categoryRepository.findAll();
//
//        Optional<Category> category = categoryRepository.findById(categoryID);
//        if(category.isPresent()){
//            CategoryResponse categoryResponse = new CategoryResponse();
//            categoryResponse.setImageUrl(category.get().getImageUrl());
//            categoryResponse.setId(category.get().getId());
//            categoryResponse.setDesc(category.get().getDescription());
//            categoryResponse.setTitle(category.get().getName());
//            return categoryResponse;
//        }
//        return null;
//    }
//
//    @GetMapping("/{categoryId}")
//    public CategoryResponse getCategoryByParam(@PathVariable(value = "categoryId") String categoryId){
////        List<Category> categoryList = Database.getInstance().getcategoryList();
////        for(Category category : categoryList){
////            if(category.getId().equals(categoryId)) {
////                CategoryResponse categoryResponse = new CategoryResponse();
////                categoryResponse.setImageUrl(category.getImageUrl());
////                categoryResponse.setId(category.getId());
////                categoryResponse.setDesc(category.getDescription());
////                categoryResponse.setTitle(category.getName());
////                return categoryResponse;
////            }
////        }
////        return null;
//
//        return getCategory(categoryId);
//    }
//
//    @GetMapping("/all")
//    public List<CategoryResponse> getCategories(){
////        List<Category> categoryList = Database.getInstance().getcategoryList();
//        List<Category> categoryList = categoryRepository.findAll();
//        List<CategoryResponse> categoryResponses = new ArrayList<>();
//        for (Category category : categoryList){
//            if(category.isActive()) {
//                CategoryResponse categoryResponse = new CategoryResponse();
//                categoryResponse.setImageUrl(category.getImageUrl());
//                categoryResponse.setId(category.getId());
//                categoryResponse.setDesc(category.getDescription());
//                categoryResponse.setTitle(category.getName());
//                categoryResponses.add(categoryResponse);
//            }
//        }
//        return categoryResponses;
//    }
//
//    @DeleteMapping
//    public boolean deleteCategory(String categoryID){
////        List<Category> categoryList = Database.getInstance().getcategoryList();
////
////        for(Category category : categoryList){
////            if(category.isActive()){
////                if(category.getId().equals(categoryID)){
////                    category.setActive(false);
////                    return true;
////                }
////            }
////        }
////        return false;
//
//        Optional<Category> categoryOptional = categoryRepository.findById(categoryID);
//
//        if(categoryOptional.isPresent()){
//            Category category = categoryOptional.get();
//            category.setActive(false);
//            categoryRepository.save(category);
//            return true;
//        }
//        return  false;
//    }
//
//    @PutMapping
//    public CategoryResponse updateCategory(CategoryRequest categoryRequest){
//        CategoryResponse categoryResponse = new CategoryResponse();
//
//        if(categoryRequest.getId() == null){
//            return categoryResponse;
//        }
//
////        List<Category> categoryList = Database.getInstance().getcategoryList();
//
//        Optional<Category> categoryOptional = categoryRepository.findById(categoryRequest.getId());
//        if (categoryOptional.isPresent()) {
//            Category category = categoryOptional.get();
//
//
//            categoryResponse.setTitle(categoryRequest.getTitle());
//            categoryResponse.setDesc(categoryRequest.getDesc());
//            categoryResponse.setImageUrl(categoryRequest.getImageUrl());
//
//            category.setName(categoryRequest.getTitle());
//            category.setDescription(categoryRequest.getDesc());
//            category.setImageUrl(categoryResponse.getImageUrl());
//
//            return categoryResponse;
//
//        }
//        return categoryResponse;
//    }
//
//
//
//
//
////    public void createCategory(){
////        Category category = new Category();
////        Scanner sc = new Scanner(System.in);
////
////        System.out.print("Enter Category id: ");
////        String id = sc.nextLine();
////        category.setId(id);
////
////        System.out.print("Enter Category name: ");
////        String name = sc.nextLine();
////        category.setName(name);
////
////        categories.add(category);
////    }
////
////    public void updateCategory(String id, String name){
////
////        for(Category category : categories){
////            if(category.getId().equals(id)){
////                category.setName(name);
////            }
////        }
////    }
////
////    public void deleteCategory(String id){
////        int i = 0;
////        for(Category category : categories){
////            if(category.getId().equals(id)){
////                categories.remove(i);
////            }
////            i++;
////        }
////    }
////
////    public void getCategory(){
////        for (Category category : categories){
////            System.out.println(category.getId() + " ");
////            System.out.print(category.getName());
////        }
////    }
////
////    public static void main(String[] args) {
////        CategoryController c = new CategoryController();
////
////        System.out.print("Enter your choice: ");
////        Scanner sc = new Scanner(System.in);
////        System.out.println("1. add Category");
////        System.out.println("2. update Category");
////        System.out.println("3. delete Category");
////        System.out.println("4. get Category");
////        System.out.println("0. Exit");
////        int choice = sc.nextInt();
////        switch (choice){
////            case 1:
////
////        }
////    }
}