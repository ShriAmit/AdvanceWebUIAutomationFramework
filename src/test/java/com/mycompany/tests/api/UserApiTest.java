package com.mycompany.tests.api;

import com.mycompany.framework.api.UserApi;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class UserApiTest {
    private final UserApi userApi = new UserApi();

    @Test
    public void createUserAndVerify() {
        Map<String, Object> payload = Map.of("name", "John", "job", "leader");
        Response res = userApi.createUser(payload);
        Assert.assertTrue(res.getStatusCode() == 201, "Expected 201 Created");
        String id = res.jsonPath().getString("id");
        Assert.assertNotNull(id, "Created user id should not be null");
    }
}
