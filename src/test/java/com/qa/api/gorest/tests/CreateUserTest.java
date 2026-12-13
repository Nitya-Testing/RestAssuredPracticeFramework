package com.qa.api.gorest.tests;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.pojo.User;
import com.qa.api.utils.CsvUtils;
import com.qa.api.utils.ExcelUtils;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateUserTest extends BaseTest{
	
	
	@DataProvider
	public Object[][] getData(){
		return new Object[][] {
			{"Ajit","male","active"},
			{"sandhya","female","inactive"},
			{"Amrita","female","active"},	
		};
	}
	
	@DataProvider
	public Object[][] getDataFromExcel(){
		return ExcelUtils.readData("users");
	}
	
	@DataProvider
	public Object[][] getDataFromCsv(){
		return CsvUtils.csvData("userdata");
	}
	
	@BeforeTest
	public void setBearerToken() {
		ConfigManager.set("bearerToken", "gorest_0cZryA6L35BzcMNYPpdV8uoe1FsWLXxIHc8o840jDJs06b8MJ");
	}
	
	
	@Test
	public void createUserTest() {
		
		String body = "  {\r\n"
				+ "        \"name\": \"Nitya Menon\",\r\n"
				+ "        \"email\": \"naveen_tanjan@von2223.test\",\r\n"
				+ "        \"gender\": \"male\",\r\n"
				+ "        \"status\": \"active\"\r\n"
				+ "    }";
		
		Response response = restClient.post(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT, body, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.statusCode(), 201);
	}
	
	@Test(dataProvider = "getDataFromCsv")
	public void createUserUsingPojo(String name,String gender, String status) {
		User user = User.builder()
		        .name(name)
		        .email(StringUtils.randomEmailIds())
		        .gender(gender)
		        .status(status)
		        .build();
		
		Response response = restClient.post(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.statusCode(), 201);
	}
	
	@Test
	public void createUsersUsingJsonFile() {
		File userFile = new File("./src/test/resources/json/user.json");
		Response response = restClient.post(GO_REST_BASE_URL, GOREST_USERS_ENDPOINT, userFile, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.statusCode(), 201);
	}

}
