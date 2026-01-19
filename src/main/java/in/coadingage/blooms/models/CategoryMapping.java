package in.coadingage.blooms.models;

import jakarta.persistence.Embeddable;

import java.util.List;

//@Embeddable
public class CategoryMapping {
    private String categoryId;
    private List<String> subCateforyIds;

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public List<String> getSubCateforyIds() {
        return subCateforyIds;
    }

    public void setSubCateforyIds(List<String> subCateforyIds) {
        this.subCateforyIds = subCateforyIds;
    }
}