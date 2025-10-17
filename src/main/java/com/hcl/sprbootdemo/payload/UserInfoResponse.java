package com.hcl.sprbootdemo.payload;



import java.util.List;

public class UserInfoResponse {

    private Long id;
    private String username;
    private List<String> roles;
    private String token; // JWT

    public UserInfoResponse() {}

    public UserInfoResponse(Long id, String username, List<String> roles, String token) {
        this.id = id;
        this.username = username;
        this.roles = roles;
        this.token = token;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
