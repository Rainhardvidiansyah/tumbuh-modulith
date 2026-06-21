package com.tumbuh.pintar.notification.api.listeners;

import com.tumbuh.pintar.user.api.events.UserCreatedEvent;
import com.tumbuh.pintar.user.api.UserPublicApi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {


    private static final Logger LOGGER = LoggerFactory.getLogger(NotificationListener.class);

    private final UserPublicApi userPublicApi;

    public NotificationListener(UserPublicApi userPublicApi) {
        this.userPublicApi = userPublicApi;
    }


    @EventListener
    public String notif(UserCreatedEvent event){
        LOGGER.info("Notif event listener get hit");
        System.out.println("Event get Called " + event.getEmail());

        return  "RETURN " + event.getEmail();
    }
}
