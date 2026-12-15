package com.qa.api.base;


import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.qa.api.client.RestClient;
import com.qa.api.manager.ConfigManager;
import com.qa.api.mocking.WireMockSetUp;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;

public class BaseTest {
	
protected static String GO_REST_BASE_URL;
	
//******* API BASE URLS *************	
 //protected static final String GO_REST_BASE_URL = "https://gorest.co.in";
 protected static final String HEROKU_BASIC_AUTH_BASE_URL = "https://the-internet.herokuapp.com";
 protected static final String SPOTIFY_OAUTH_BASE_URL = "https://accounts.spotify.com";
 protected static final String FAKE_PRODUCT_BASE_URL = "https://fakestoreapi.com";
 protected static final String MOCK_SERVER_BASE_URL = "http://localhost:6060";
 
 
 
 
 
 //******* API ENDPOINTS **************
 protected static final String GOREST_USERS_ENDPOINT = "/public/v2/users";
 protected static final String HEROKU_BASIC_AUTH_ENDPOINT = "/basic_auth";
 protected static final String SPOTIFY_OAUTH_ENDPOINT = "/api/token";
 protected static final String FAKE_PRODUCT_GET_PRODUCTS_ENDPOINT = "/products";

 
 //***** RestClient ****************
 protected RestClient restClient;
 
 @BeforeTest()
 public void setup() {
	 restClient = new RestClient();
	 WireMockSetUp.startWireMockServer();
 }
 
 @BeforeSuite
 public void initSetup() {
	 RestAssured.filters(new AllureRestAssured());
	 GO_REST_BASE_URL = ConfigManager.get("baseurlgorest");
 }
 
 @AfterTest
 public void tearDown() {
	 WireMockSetUp.stopWireMockServer();
 }

}
