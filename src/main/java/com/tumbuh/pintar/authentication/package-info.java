@ApplicationModule(
        displayName = "Authentication Management",
        allowedDependencies = {
                //"user :: events",
                "user :: api",
                "user :: request"

        }

)
package com.tumbuh.pintar.authentication;

import org.springframework.modulith.ApplicationModule;