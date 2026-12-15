package com.qa.api.mocking.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.mocking.APIMocks;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class MockGetUserApiTest extends BaseTest {
	
	@Test
	public void getDummyUserMockApiTest() {
		APIMocks.defineGetUserMock();
		Response response = restClient.get(MOCK_SERVER_BASE_URL, "/api/users", null, null, AuthType.NO_AUTH, ContentType.ANY);
		
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	@Test
	public void getDummyUserMockApiWithParams() {
		Map<String,String> queryParams =new HashMap<>();
		queryParams.put("name", "Nitya");
		
		APIMocks.defineUserMockWithQueryParms();
		Response response = restClient.get(MOCK_SERVER_BASE_URL, "/api/users", queryParams, null, AuthType.NO_AUTH, ContentType.ANY);
		Assert.assertEquals(response.statusCode(), 200);
	}
	
}
