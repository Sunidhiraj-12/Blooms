package in.coadingage.blooms.dto;

import java.sql.Timestamp;

public class SubCategoryRequest {

    private String categoryID;
    private String name;
    private  String description;
    private String createdBy;
    private String id;

    public String getId() {
        return id;
    }

    public SubCategoryRequest(String categoryID, String name, String description, String createdBy) {
        this.categoryID = categoryID;
        this.name = name;
        this.description = description;
        this.createdBy = createdBy;
    }

    public String getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(String categoryID) {
        this.categoryID = categoryID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public void setId(String id) {
        this.id = id;
    }
}
