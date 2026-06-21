package com.tumbuh.pintar.user.api.events;


public class UserCreatedEvent {

    private final String email;


    public UserCreatedEvent(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
