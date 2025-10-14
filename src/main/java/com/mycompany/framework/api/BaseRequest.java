package com.mycompany.framework.api;

import com.mycompany.framework.config.ConfigManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class BaseRequest {
    protected static final RequestSpecification requestSpec;

    static {
        requestSpec = new RequestSpecBuilder()
                .setBaseUri(ConfigManager.getApiBase())
                .addHeader("Content-Type", "application/json")
                .build();
    }
}
