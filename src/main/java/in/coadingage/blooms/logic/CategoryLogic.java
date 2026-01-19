package in.coadingage.blooms.logic;

import in.coadingage.blooms.models.Category;

import java.util.ArrayList;
import java.util.List;

public class CategoryLogic {

    private List<Category> categories = new ArrayList<>();

    public List<Category> getCategories() {
        createCategory();
        return categories;
    }

    private void createCategory(){
        Category category = new Category();
        category.setName("Technology");
        category.setId("cat001");
        categories.add(category);
        Category categoryB = new Category();
        categoryB.setName("Health");
        categoryB.setId("cat002");
        categories.add(categoryB);
        Category categoryC = new Category();
        categoryC.setName("Politics");
        categoryC.setId("cat003");
        categories.add(categoryC);
    }
}