package in.coadingage.blooms.dto;

public class CategoryRequest {
    private String title;
    private String desc;
    private String imageUrl;
    private String id;
    private String createdById;


    public CategoryRequest(String title, String desc, String imageUrl,String createdById) {
        this.title = title;
        this.desc = desc;
        this.imageUrl = imageUrl;

        this.createdById = createdById;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getCreatedById() {
        return createdById;
    }

    public void setCreatedById(String createdById) {
        this.createdById = createdById;
    }
}