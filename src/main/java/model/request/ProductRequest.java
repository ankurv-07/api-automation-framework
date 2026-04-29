package model.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductRequest {

    private String email;
    private String project_id;

    public ProductRequest(String email, String project_id) {
        this.email = email;
        this.project_id = project_id;
    }

    public String getEmail() { return email; }
    public String getProject_id() { return project_id; }
}
