package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.pojo.User;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteUserTest extends BaseTest{
	
	@BeforeTest
	public void setBearerToken() {
		ConfigManager.set("bearerToken", "gorest_0cZryA6L35BzcMNYPpdV8uoe1FsWLXxIHc8o840jDJs06b8MJ");
	}
	
	@Test
	public void deleteUserTest() {
		//create a fresh user
		User user = User.builder()
		        .name("Nityaa")
		        .email(StringUtils.randomEmailIds())
		        .gender("male")
		        .status("active")
		        .build();
	
		Response response = restClient.post(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.statusCode(), 201);
		
		int userid = response.jsonPath().getInt("id");
		System.out.println("New User created with Id -->>> " + userid);
		
		//get the user
		Response getUserResponse = restClient.get(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT+"/"+userid, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(getUserResponse.statusCode(), 200);
		Assert.assertEquals(getUserResponse.jsonPath().getInt("id"), userid);
		
		//delete the user
		Response deleteResponse = restClient.delete(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT+"/"+userid, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(deleteResponse.statusCode(), 204);
		
		//get the user again
		Response againGetUserResponse = restClient.get(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT+"/"+userid, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(againGetUserResponse.statusCode(), 404);
		Assert.assertEquals(againGetUserResponse.jsonPath().getString("message"), "Resource not found");
		
		
		
	}

}
