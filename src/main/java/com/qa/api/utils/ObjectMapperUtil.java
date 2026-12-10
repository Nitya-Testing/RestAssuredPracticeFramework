package com.qa.api.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qa.api.exceptions.ApiException;

import io.restassured.response.Response;

public class ObjectMapperUtil {
	
	public static ObjectMapper objectMapper = new ObjectMapper();
	
	public static <T>T  deserialize(Response response, Class<T> targetClass) {
		
		try {
			return objectMapper.readValue(response.getBody().asString(), targetClass);
		} catch (Exception e) {
			throw new ApiException("Desrialization is failed... " + targetClass.getName());
		}
		
	}

}
