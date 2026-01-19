package in.coadingage.blooms.dto;

public class UserRequest {

    private String username;
    private  String email;
    private String name;
    private String profileUrl;
    private String password;
    private String id;

    public UserRequest(String password, String profileUrl, String name, String email, String username) {
        this.password = password;
        this.profileUrl = profileUrl;
        this.name = name;
        this.email = email;
        this.username = username;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProfileUrl() {
        return profileUrl;
    }

    public void setProfileUrl(String profileUrl) {
        this.profileUrl = profileUrl;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}