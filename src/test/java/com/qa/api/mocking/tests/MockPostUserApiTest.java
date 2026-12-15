package com.qa.api.mocking.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.mocking.APIMocks;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class MockPostUserApiTest extends BaseTest {
	
	@Test
	public void createMockUserTest() {
		String body = "{\r\n"
				+ "        \"id\": 8738089,\r\n"
				+ "        \"name\": \"Nitya\",\r\n"
				+ "        \"email\": \"api1797317118962@gmail.com\",\r\n"
				+ "        \"gender\": \"male\",\r\n"
				+ "        \"status\": \"active\"\r\n"
				+ "    }";
		APIMocks.defineCreateUserMock();
		Response response = restClient.post(MOCK_SERVER_BASE_URL, "/api/users", body, null, null, AuthType.NO_AUTH, ContentType.JSON);
		
		Assert.assertEquals(response.statusCode(), 201);
		
	}

}
