package in.coadingage.blooms;

import in.coadingage.blooms.models.Blog;
import in.coadingage.blooms.models.Category;
import in.coadingage.blooms.models.SubCategory;
import in.coadingage.blooms.models.Users;

import java.util.ArrayList;
import java.util.List;

public class Database {

    private static Database instance = null;

    private Database(){

    }

    public static Database getInstance() {
        if(instance == null){
            instance = new Database();
        }
        return instance;
    }

    private List<Category> categoryList = new ArrayList<>();

    public List<Category> getcategoryList(){
        return categoryList;
    }

    private  List<SubCategory> subCategoryList = new ArrayList<>();
    public List<SubCategory> getSubCategoryList(){
        return subCategoryList;
    }
   public  List<Blog> blogList = new ArrayList<>();
    public  List<Blog> getBlogList(){
        return  blogList;
    }
    public List<Users> usersList = new ArrayList<>();
    public List<Users> getUserList(){
        return usersList;
    }

}