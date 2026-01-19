package in.coadingage.blooms;

import in.coadingage.blooms.controller.CategoryController;
import in.coadingage.blooms.dto.CategoryRequest;

public class UIClient {
    public static void main(String[] args) {
        System.out.println("UI Client Started");

        CategoryController categoryController = new CategoryController();

        //categoryController.createCategory(new CategoryRequest("Technology", "All about technology", "https://assets.peoplematters.in/images/16dfda3e-46bd-45fd-8a14-39c38f59e033.jpg"));

        //registration - register a new user, as will also have an admin user
        //login - login existing user
        //admin dashboard - manage categories, sub-categories, blogs, users
        //user dashboard - view blogs, profile, settings, create blogs


    }
}