package com.qa.api.base;

import org.testng.annotations.BeforeTest;

import com.qa.api.client.RestClient;

public class BaseTest {
	
//******* API BASE URLS *************	
 protected static final String GO_REST_BASE_URL = "https://gorest.co.in";
 protected static final String HEROKU_BASIC_AUTH_BASE_URL = "https://the-internet.herokuapp.com";
 protected static final String SPOTIFY_OAUTH_BASE_URL = "https://accounts.spotify.com";
 
 
 
 
 //******* API ENDPOINTS **************
 protected static final String GOREST_USERS_ENDPOINT = "/public/v2/users";
 protected static final String HEROKU_BASIC_AUTH_ENDPOINT = "/basic_auth";
 protected static final String SPOTIFY_OAUTH_ENDPOINT = "/api/token";

 
 //***** RestClient ****************
 protected RestClient restClient;
 
 @BeforeTest
 public void initSetup() {
	 restClient = new RestClient();
 }

}
