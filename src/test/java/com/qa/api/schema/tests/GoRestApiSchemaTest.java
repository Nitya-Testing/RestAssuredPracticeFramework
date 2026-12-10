package com.qa.api.schema.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.utils.SchemaValidator;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GoRestApiSchemaTest extends BaseTest {
	
	@BeforeTest
	public void setBearerToken() {
		ConfigManager.set("bearerToken", "gorest_0cZryA6L35BzcMNYPpdV8uoe1FsWLXxIHc8o840jDJs06b8MJ");
	}
	
	
	@Test
	public void getUsersApiSchemaTest() {
		Response response = restClient.get(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(SchemaValidator.validateSchema(response,"gorestAllUsersJsonSchema.json"));
		
	}

}
