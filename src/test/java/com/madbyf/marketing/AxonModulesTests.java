package com.madbyf.marketing;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class AxonModulesTests {

    @Test
    void modulesVerify() {
        ApplicationModules.of(MarketingApplication.class).verify();
    }
}
