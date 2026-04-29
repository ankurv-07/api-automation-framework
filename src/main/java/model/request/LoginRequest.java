package model.request;

public class LoginRequest {

    private String email;
    private String project_id;

    public LoginRequest(String email, String project_id) {
        this.email = email;
        this.project_id = project_id;
    }

    public String getEmail() { return email; }
    public String getProject_id() { return project_id; }
}