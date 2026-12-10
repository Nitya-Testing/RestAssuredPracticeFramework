package com.qa.api.gorest.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetUserTest extends BaseTest{
	
	
	@BeforeTest
	public void setBearerToken() {
		ConfigManager.set("bearerToken", "gorest_0cZryA6L35BzcMNYPpdV8uoe1FsWLXxIHc8o840jDJs06b8MJ");
	}
	
	@Test
	public void getAllUsersTest() {
		Response response = restClient.get(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.statusLine().contains("OK"));
	}
	
	@Test
	public void getAllUsersWithQueryParamsTest() {
        Map<String,String> queryParams = new HashMap<>();
        queryParams.put("name", "naveen");
        queryParams.put("status", "active");
        
        
        Response response = restClient.get(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT, queryParams, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.statusLine().contains("OK"));
        
	}

}
