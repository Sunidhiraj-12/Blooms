package in.coadingage.blooms.logic;

import in.coadingage.blooms.models.Blog;
import in.coadingage.blooms.models.CategoryMapping;

import java.util.ArrayList;
import java.util.List;

public class BlogLogic {

    public static void main(String[] args) {
        BlogLogic blogLogic = new BlogLogic();
        blogLogic.createBolg();
    }

    public void createBolg(){
        Blog blog = new Blog();
        blog.setAuthorId("author001");
        blog.setTitle("AI Impacts and Future");
        blog.setDescription("AI is transforming the world...");

        List<CategoryMapping> categoryMappings = new ArrayList<>();

        CategoryMapping categoryMapping = new CategoryMapping();
        categoryMapping.setCategoryId("cat001");

        List<String> subCateogoryIds = new ArrayList<>();
        subCateogoryIds.add("cat001_subA");
        subCateogoryIds.add("cat001_subB");
        categoryMapping.setSubCateforyIds(subCateogoryIds);
        categoryMappings.add(categoryMapping);

        CategoryMapping categoryMappingB = new CategoryMapping();
        categoryMappingB.setCategoryId("cat002");

        List<String> subCateogoryIdsB = new ArrayList<>();
        subCateogoryIdsB.add("cat002_subA");
        subCateogoryIdsB.add("cat002_subB");
        categoryMappingB.setSubCateforyIds(subCateogoryIdsB);
        categoryMappings.add(categoryMappingB);

        CategoryMapping categoryMappingC = new CategoryMapping();
        categoryMappingC.setCategoryId("cat003");

        List<String> subCateogoryIdsC = new ArrayList<>();
        subCateogoryIdsC.add("cat003_subA");
        subCateogoryIdsC.add("cat003_subB");
        categoryMappingC.setSubCateforyIds(subCateogoryIdsC);
        categoryMappings.add(categoryMappingC);

        blog.setCateforyMappings(categoryMappings);

        for (CategoryMapping cm : blog.getCateforyMappings()){
            System.out.println("Category ID: " + cm.getCategoryId());
            for(String subCatId : cm.getSubCateforyIds()){
                System.out.println(" - SubCategory ID: " + subCatId);
            }
        }
    }
}