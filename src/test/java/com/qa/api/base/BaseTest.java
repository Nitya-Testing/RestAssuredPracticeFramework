package com.qa.api.base;

import org.testng.annotations.BeforeTest;

import com.qa.api.client.RestClient;

public class BaseTest {
	
//******* API BASE URLS *************	
 protected static final String GO_REST_BASE_URL = "https://gorest.co.in";
 
 
 
 //******* API ENDPOINTS **************
 protected static final String GOREST_USERS_ENDPOINT = "/public/v2/users";

 
 //***** RestClient ****************
 protected RestClient restClient;
 
 @BeforeTest
 public void initSetup() {
	 restClient = new RestClient();
 }

}
