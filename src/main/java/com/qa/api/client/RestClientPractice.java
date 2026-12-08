package com.qa.api.client;

import static io.restassured.RestAssured.expect;

import java.util.Map;

import com.qa.api.constants.AuthType;
import com.qa.api.exceptions.ApiException;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class RestClientPractice {
	
	//define responseSpecification
	
	ResponseSpecification response200 = expect().statusCode(200);
	
	private RequestSpecification setUpRequest(String baseUrl, ContentType contentType, AuthType authType) {
		RequestSpecification request = RestAssured.given().log().all().baseUri(baseUrl).contentType(contentType).accept(contentType);
		
		switch (authType) {
		case BEARER_TOKEN:
			request.header("Authorization" , "Bearer ");
			break;
		
		case BASIC_AUTH:
			request.header("Authorization" , "Basic ");
			break;
			
		case API_KEY:
			request.header("x-api-key" , "api-key ");
			break;
			
		case NO_AUTH:
			System.out.println("No Authorization is required..");
			break;

		default:
			System.out.println("Please pass valic Auth Type");
			throw new ApiException("###### INVALID API AUTH TYPE ########");
		}
		
		return request;
	}
	
	
	private void addParams(RequestSpecification request,Map<String,String> queryParams, Map<String,String> pathParms ) {
		if(queryParams != null) {
			request.queryParams(queryParams);
		}
		
		if(pathParms != null) {
			request.pathParams(pathParms);
		}
	}
	
	
	/**
	 * 
	 * @param baseUrl
	 * @param endPoint
	 * @param contentType
	 * @param authType
	 * @param queryParams
	 * @param pathParms
	 * @return Response
	 */
	public Response get(String baseUrl, String endPoint, ContentType contentType, AuthType authType, Map<String,String> queryParams, Map<String,String> pathParms) {
		
		RequestSpecification request = setUpRequest(baseUrl,contentType,authType);
		addParams(request,queryParams,pathParms);
		
		Response response = request.get(endPoint).then().spec(response200).extract().response();
		response.prettyPrint();
		return response;
	}

}
