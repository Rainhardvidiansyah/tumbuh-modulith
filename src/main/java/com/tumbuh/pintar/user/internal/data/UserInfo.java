package com.tumbuh.pintar.user.internal.data;


public class UserInfo {

    private Long id;

    private String email;

    private String userName;

    private boolean enabled;


    public UserInfo(){}

    public UserInfo(Long id, String email, String userName, boolean enabled) {
        this.id = id;
        this.email = email;
        this.userName = userName;
        this.enabled = enabled;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
