package com.tumbuh.pintar.role.internal.data;

public class Authorities {

    private Long id;
    private String authoritiesName;

    public Authorities() {
    }

    public Authorities(Long id, String authoritiesName) {
        this.id = id;
        this.authoritiesName = authoritiesName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAuthoritiesName() {
        return authoritiesName;
    }

    public void setAuthoritiesName(String authoritiesName) {
        this.authoritiesName = authoritiesName;
    }
}
