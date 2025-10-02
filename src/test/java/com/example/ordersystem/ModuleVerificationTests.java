package com.example.ordersystem;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;
import org.springframework.modulith.test.ApplicationModuleTest;

public class ModuleVerificationTests {

    @Test
    void createApplicationModuleModel() {
        ApplicationModules modules = ApplicationModules.of(OrdersystemWithModulithApplication.class);
        modules.forEach(System.out::println);
    }

    @Test
    void verifyModules() {
        ApplicationModules modules = ApplicationModules.of(OrdersystemWithModulithApplication.class);
        modules.verify();
    }

    @Test
    void createModuleDocumentation() {
        ApplicationModules modules = ApplicationModules.of(OrdersystemWithModulithApplication.class);
        new Documenter(modules)
                .writeDocumentation()
                .writeIndividualModulesAsPlantUml();
    }
}
