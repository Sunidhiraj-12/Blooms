package in.coadingage.blooms.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubCategoryDetail {

    private String subcategoryId;
    private String name;

    public String getSubcategoryId() {
        return subcategoryId;
    }

    public void setSubcategoryId(String subcategoryId) {
        this.subcategoryId = subcategoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
