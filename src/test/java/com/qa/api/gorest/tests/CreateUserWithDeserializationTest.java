package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.pojo.User;
import com.qa.api.utils.ObjectMapperUtil;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateUserWithDeserializationTest extends BaseTest {
	
	
	@BeforeTest
	public void setAccessToken() {
		ConfigManager.set("bearerToken", "gorest_0cZryA6L35BzcMNYPpdV8uoe1FsWLXxIHc8o840jDJs06b8MJ");
	}
	
	@Test()
	public void getAUserTest() {
		//POST:
		
		User user = new User(null,"Nitya", StringUtils.randomEmailIds(), "male", "active");
		
		Response response = restClient.post(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT, user, null, null, AuthType.BEARER_TOKEN,ContentType.JSON);
		int userId = response.jsonPath().getInt("id");
		System.out.println("Created userid is -->> "+userId);
		
		//GET:
		Response getResponse = restClient.get(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT+"/"+userId, null, null, AuthType.BEARER_TOKEN,ContentType.JSON);
		User userResponse = ObjectMapperUtil.deserialize(getResponse, User.class);
		
		Assert.assertEquals(userResponse.getId(), userId);
		Assert.assertEquals(userResponse.getName(), user.getName());
		Assert.assertEquals(userResponse.getEmail(), user.getEmail());
		Assert.assertEquals(userResponse.getGender(), user.getGender());
		Assert.assertEquals(userResponse.getStatus(), user.getStatus());
	}

}
