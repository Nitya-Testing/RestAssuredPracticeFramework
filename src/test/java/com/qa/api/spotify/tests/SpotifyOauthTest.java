package com.qa.api.spotify.tests;

import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.manager.ConfigManager;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class SpotifyOauthTest extends BaseTest {
	
	@Test
	public void getAccessToken() {
		Response response = restClient.post(SPOTIFY_OAUTH_BASE_URL, SPOTIFY_OAUTH_ENDPOINT, ContentType.URLENC, ConfigManager.get("clientid_spotify"), ConfigManager.get("clientsecret_spotify"), ConfigManager.get("granttype_spotify"));
		String access_token = response.jsonPath().getString("access_token");
		
		System.out.println("Access Token is ->>>>>> " + access_token);
	}

}
