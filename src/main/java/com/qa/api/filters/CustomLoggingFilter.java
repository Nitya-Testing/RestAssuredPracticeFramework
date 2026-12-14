package com.qa.api.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class CustomLoggingFilter implements Filter {

	@Override
	public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec,
			FilterContext ctx) {
		System.out.println("===== REQUEST DETAILS =====");

        System.out.println("Method: " + requestSpec.getMethod());
        System.out.println("URI: " + requestSpec.getURI());
        System.out.println("Headers: " + requestSpec.getHeaders());

        long startTime = System.currentTimeMillis();

        Response response = ctx.next(requestSpec, responseSpec);

        long endTime = System.currentTimeMillis();

        System.out.println("===== RESPONSE DETAILS =====");

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Time: " + (endTime - startTime) + " ms");
        System.out.println("Response Body: " + response.getBody().asString());

        return response;
	}

}
