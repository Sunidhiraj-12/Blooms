package in.coadingage.blooms.models;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
@Document(collection = "blogs")
public class Blog {

    @Id
    private String id;
    private String title;
    private String description;
    private String content;
    private String status;
    private String authorId;
    private LocalDateTime createdDTTM;


    //@ElementCollection
    private List<CategoryMapping> cateforyMappings;




    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAuthorId() {
        return authorId;
    }

    public void setAuthorId(String authorId) {
        this.authorId = authorId;
    }


    public LocalDateTime getCreatedDTTM() {
        return createdDTTM;
    }

    public void setCreatedDTTM(LocalDateTime createdDTTM) {
        this.createdDTTM = createdDTTM;
    }

    public List<CategoryMapping> getCateforyMappings() {
        return cateforyMappings;
    }

    public void setCateforyMappings(List<CategoryMapping> cateforyMappings) {
        this.cateforyMappings = cateforyMappings;
    }
}