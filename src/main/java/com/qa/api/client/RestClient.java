package com.qa.api.client;

import static io.restassured.RestAssured.expect;

import java.io.File;
import java.util.Base64;
import java.util.Map;

import com.qa.api.constants.AuthType;
import com.qa.api.exceptions.ApiException;
import com.qa.api.filters.CustomLoggingFilter;
import com.qa.api.manager.ConfigManager;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import static org.hamcrest.Matchers.*;

public class RestClient {
	
	//Define responseSpec
	private ResponseSpecification responseSpec200or201 = expect().statusCode(anyOf(equalTo(200), equalTo(201)));
	private ResponseSpecification responseSpec204 = expect().statusCode(204);
	private ResponseSpecification responseSpec200or404 = expect().statusCode(anyOf(equalTo(200), equalTo(404)));
	
	private RequestSpecification setUpRequest(String baseUrl,AuthType authType,ContentType contentType) {
		
		
		RequestSpecification request = RestAssured.given().filter(new CustomLoggingFilter()).baseUri(baseUrl).contentType(contentType).accept(contentType);
		
		switch (authType) {
		case BEARER_TOKEN:
			request.header("Authorization", "Bearer "+ConfigManager.get("bearerToken"));
			break;
		
		case BASIC_AUTH:
			request.header("Authorization", "Basic " + generateBasicAuthToken());
			break;
			
		case API_KEY:
			request.header("x-api-key", "api key  ");
			break;
			
		case NO_AUTH:
			System.out.println("Auth is not required...");
			break;

		default:
			System.out.println("Please pass correct auth type");
			throw new ApiException("####### INVALID API AUTH ###############");
		}
		return request;
	}
	
	private String generateBasicAuthToken() {
		String credentials = ConfigManager.get("basicauthusername").trim()+":"+ConfigManager.get("basicauthpassword").trim();
		return Base64.getEncoder().encodeToString(credentials.getBytes());
	}
	
	
	private void applyParams(RequestSpecification request,Map<String,String> queryParms, Map<String,String> pathParams) {
		
		if(queryParms != null) {
			request.queryParams(queryParms);
		}
		
		if(pathParams != null) {
			request.pathParams(pathParams);
		}
		
	}
	
	/**
	 * This method is used to call GET APIs..
	 * @param baseUrl
	 * @param endPoint
	 * @param queryParms
	 * @param pathParams
	 * @param authType
	 * @param contentType
	 * @return response
	 */
	public Response get(String baseUrl, String endPoint, Map<String,String> queryParms, Map<String,String> pathParams, AuthType authType, ContentType contentType) {
		
		RequestSpecification request = setUpRequest(baseUrl,authType,contentType);
		applyParams(request,queryParms,pathParams);
		
		Response response = request.get(endPoint).then().spec(responseSpec200or404).extract().response();
		response.prettyPrint();
		
		return response;
		
	}
	
	
	
	/**
	 * This method is used to create resource with any type of body except file type
	 * @param <T>
	 * @param baseUrl
	 * @param endPoint
	 * @param body
	 * @param queryParms
	 * @param pathParams
	 * @param authType
	 * @param contentType
	 * @return Response
	 */
	public <T>Response post(String baseUrl, String endPoint, T body, Map<String,String> queryParms, Map<String,String> pathParams, AuthType authType, ContentType contentType) {
		RequestSpecification request = setUpRequest(baseUrl,authType,contentType);
		applyParams(request,queryParms,pathParams);
		
		Response response = request.urlEncodingEnabled(false).body(body).post(endPoint).then().spec(responseSpec200or201).extract().response();
		response.prettyPrint();
		return response;
	}
	
	/**
	 * This method is used to create resource with body of file type
	 * @param <T>
	 * @param baseUrl
	 * @param endPoint
	 * @param body
	 * @param queryParms
	 * @param pathParams
	 * @param authType
	 * @param contentType
	 * @return Response
	 */
	public Response post(String baseUrl, String endPoint, File body, Map<String,String> queryParms, Map<String,String> pathParams, AuthType authType, ContentType contentType) {
		RequestSpecification request = setUpRequest(baseUrl,authType,contentType);
		applyParams(request,queryParms,pathParams);
		
		Response response = request.urlEncodingEnabled(false).body(body).post(endPoint).then().spec(responseSpec200or201).extract().response();
		response.prettyPrint();
		return response;
	}
	
	
	/**
	 * This method is used to get access token for Oauth2.0 based apis
	 * @param baseUrl
	 * @param endPoint
	 * @param contentType
	 * @param clientId
	 * @param clientSecret
	 * @param grantType
	 * @return
	 */
	public Response post(String baseUrl, String endPoint,ContentType contentType, String clientId, String clientSecret,String grantType) {
		Response response = RestAssured.given().contentType(contentType).formParam("client_id", clientId)
		.formParam("client_secret", clientSecret).formParam("grant_type", grantType).when().urlEncodingEnabled(false).post(baseUrl+endPoint);
		
		response.prettyPrint();
		return response;
	}
	
	
	/**
	 * This method is used to update resource with body of any type
	 * @param <T>
	 * @param baseUrl
	 * @param endPoint
	 * @param body
	 * @param queryParms
	 * @param pathParams
	 * @param authType
	 * @param contentType
	 * @return Response
	 */
	public <T>Response put(String baseUrl, String endPoint, T body, Map<String,String> queryParms, Map<String,String> pathParams, AuthType authType, ContentType contentType) {
		RequestSpecification request = setUpRequest(baseUrl,authType,contentType);
		applyParams(request,queryParms,pathParams);
		
		Response response = request.body(body).put(endPoint).then().spec(responseSpec200or201).extract().response();
		response.prettyPrint();
		return response;
	}
	
	
	/**
	 * This method is used to patch update the resource with body of any type
	 * @param <T>
	 * @param baseUrl
	 * @param endPoint
	 * @param body
	 * @param queryParms
	 * @param pathParams
	 * @param authType
	 * @param contentType
	 * @return Response
	 */
	public <T>Response patch(String baseUrl, String endPoint, T body, Map<String,String> queryParms, Map<String,String> pathParams, AuthType authType, ContentType contentType) {
		RequestSpecification request = setUpRequest(baseUrl,authType,contentType);
		applyParams(request,queryParms,pathParams);
		
		Response response = request.body(body).patch(endPoint).then().spec(responseSpec200or201).extract().response();
		response.prettyPrint();
		return response;
	}
	
	
	/**
	 * This method is used to delete the resource
	 * @param <T>
	 * @param baseUrl
	 * @param endPoint
	 * @param authType
	 * @param contentType
	 * @return Response
	 */
	public Response delete(String baseUrl, String endPoint, AuthType authType, ContentType contentType) {
		RequestSpecification request = setUpRequest(baseUrl,authType,contentType);
		
		Response response = request.delete(endPoint).then().spec(responseSpec204).extract().response();
		response.prettyPrint();
		return response;
	}


	

}
