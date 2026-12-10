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

public class UpdateUserTest extends BaseTest{
	
	@BeforeTest
	public void setBearerToken() {
		ConfigManager.set("bearerToken", "gorest_0cZryA6L35BzcMNYPpdV8uoe1FsWLXxIHc8o840jDJs06b8MJ");
	}
	
	@Test
	public void updateUserTest() {
		//Create a User
		User user = User.builder()
		        .name("Aditya")
		        .email(StringUtils.randomEmailIds())
		        .gender("male")
		        .status("active")
		        .build();
		
		Response response = restClient.post(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.statusCode(), 201);
		
		int userId = response.jsonPath().getInt("id");
		System.out.println("New Userid Created is "+ userId);
		
		//Get the same user
		Response getResponse = restClient.get(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT+"/"+userId, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(getResponse.statusCode(), 200);
		Assert.assertEquals(getResponse.jsonPath().getInt("id"), userId);
		
		//update the user using put call
		//update the same user object properties
		user.setName("Aman");
		user.setEmail(StringUtils.randomEmailIds());
		Response putResponse = restClient.put(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT+"/"+userId, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(putResponse.jsonPath().get("name"), user.getName());
		Assert.assertEquals(putResponse.jsonPath().get("email"), user.getEmail());
	}

}
