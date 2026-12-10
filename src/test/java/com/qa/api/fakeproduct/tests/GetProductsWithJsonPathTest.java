package com.qa.api.fakeproduct.tests;

import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.utils.JsonPathValidator;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetProductsWithJsonPathTest extends BaseTest {

	@Test
	public void getAllProductsTest() {
		Response response = restClient.get(FAKE_PRODUCT_BASE_URL, FAKE_PRODUCT_GET_PRODUCTS_ENDPOINT, null, null, AuthType.NO_AUTH, ContentType.ANY);
		List<Number> productList = JsonPathValidator.readList(response, "$[?(@.price>50)].price");
		
		System.out.println(productList);
		
		List<Map<String,Object>> idTitleList = JsonPathValidator.readListOfMaps(response, "$[*].[\"id\",\"title\"]");
		System.out.println(idTitleList);
	}
}
