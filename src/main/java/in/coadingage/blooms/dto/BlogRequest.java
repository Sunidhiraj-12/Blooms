

package in.coadingage.blooms.dto;

import in.coadingage.blooms.models.CategoryMapping;

import java.util.List;

public class BlogRequest {
    private String title;
    private String description;
    private String content;
    private String authorId;
    private String Id;
    private List<CategoryMapping> categoryMappings;

    public BlogRequest(String title, String description, String content, String authorId, List<CategoryMapping> categoryMappings) {
        this.title = title;
        this.description = description;
        this.content = content;
        this.authorId = authorId;
        this.categoryMappings = categoryMappings;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthorId() {
        return authorId;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public void setAuthorId(String authorId) {
        this.authorId = authorId;
    }


    public List<CategoryMapping> getCategoryMappings() {
        return categoryMappings;
    }

    public void setCategoryMappings(List<CategoryMapping> categoryMappings) {
        this.categoryMappings = categoryMappings;
    }
}