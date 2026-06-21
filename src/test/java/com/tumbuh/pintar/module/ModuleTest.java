package com.tumbuh.pintar.module;

import com.tumbuh.pintar.TumbuhPintarApplication;
import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;





public class ModuleTest {

    @Test
    void ApplicationModule(){
        ApplicationModules modules = ApplicationModules.of(TumbuhPintarApplication.class);
        modules.forEach(System.out::println);

        modules.verify();
    }


    @Test
    void createDocumentation(){
        ApplicationModules modules = ApplicationModules.of(TumbuhPintarApplication.class);
        new Documenter(modules).writeDocumentation();
    }

    @Test
    void ApplicationModuleTestViolation(){
//        ApplicationModules modules =
                ApplicationModules.of(TumbuhPintarApplication.class)
                        .detectViolations()
                                .filter(violation -> violation.hasMessageContaining("user"))
                                        .throwIfPresent();


//        modules.verify();
    }


}
