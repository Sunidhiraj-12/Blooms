package in.coadingage.blooms.logic;

import in.coadingage.blooms.models.Category;
import in.coadingage.blooms.models.SubCategory;

import java.util.ArrayList;
import java.util.List;

public class SubCategoryLogic {

    private List<SubCategory> subCategories = new ArrayList<>();

    private List<SubCategory> getSubCategories(){
        createSubCategories();
        return subCategories;
    }
    public void createSubCategories () {
        List<Category> categories = new CategoryLogic().getCategories();

        for (Category category : categories){
            SubCategory subCategory = new SubCategory();
            subCategory.setId(category.getId() + "_subA");
            subCategory.setCategoryID(category.getId());
            subCategory.setName("SubCategory A of" + category.getName());
            subCategories.add(subCategory);
            SubCategory subCategoryB = new SubCategory();
            subCategoryB.setId(category.getId() + "_subB");
            subCategoryB.setCategoryID(category.getId());
            subCategoryB.setName("SubCategory B of" + category.getName());
            subCategories.add(subCategoryB);
            SubCategory subCategoryC = new SubCategory();
            subCategoryC.setId(category.getId() + "_subC");
            subCategoryC.setCategoryID(category.getId());
            subCategoryC.setName("SubCategory  C of" + category.getName());
            subCategories.add(subCategoryC);
        }
    }

}