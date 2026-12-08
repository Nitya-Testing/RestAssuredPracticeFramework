package com.qa.api.gorest.tests;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.User;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateUserTest extends BaseTest{
	
	
	@Test
	public void createUserTest() {
		
		String body = "  {\r\n"
				+ "        \"name\": \"Nitya Menon\",\r\n"
				+ "        \"email\": \"naveen_tanjan@von.test\",\r\n"
				+ "        \"gender\": \"male\",\r\n"
				+ "        \"status\": \"active\"\r\n"
				+ "    }";
		
		Response response = restClient.post(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT, body, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.statusCode(), 201);
	}
	
	@Test
	public void createUserUsingPojo() {
		User user = User.builder()
		        .name("Nityaa")
		        .email(StringUtils.randomEmailIds())
		        .gender("male")
		        .status("active")
		        .build();
		
		Response response = restClient.post(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.statusCode(), 201);
	}
	
	@Test
	public void createUsersUsingJsonFile() {
		File userFile = new File("./src/test/resource/json/user.json");
		Response response = restClient.post(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT, userFile, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.statusCode(), 201);
	}

}
