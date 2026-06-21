
@ApplicationModule(
        displayName = "Notification Management",
        allowedDependencies = {
                "user :: events",
                "user :: api"
        }
)
package com.tumbuh.pintar.notification;

import org.springframework.modulith.ApplicationModule;

//ref: https://docs.spring.io/spring-modulith/reference/fundamentals.html#:~:text=In%20case%20you%20would%20like%20to%20expose%20additional%20packages%20to,PackageInfo%20.&text=Kotlin-,@org.,Copied!&text=Kotlin-,@org.,Copied!&text=Note%20how%20we%20concatenate%20the,the%20SPI%20one%20are%20accessible.&text=Kotlin-,@org.,Copied!&text=If%20you%20require%20more%20generic,check%20out%20the%20customization%20section.