package com.qa.api.mocking;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class APIMocks {

	// ************ Create a Mock/Stub for GET call *************************
	public static void defineGetUserMock() {
		stubFor(get(urlEqualTo("/api/users")).willReturn(aResponse().withStatus(200)
				.withHeader("Content-Type", "application/json").withBodyFile("mockuser.json")));
	}

	public static void defineUserMockWithQueryParms() {
		stubFor(get(urlPathEqualTo("/api/users")).withQueryParam("name", equalTo("Nitya")).willReturn(aResponse()
				.withStatus(200).withHeader("Content-Type", "application/json").withBodyFile("mockuser.json")));
	}

	// ************ Create a Mock/Stub for POST call *************************
	public static void defineCreateUserMock() {
		stubFor(post(urlEqualTo("/api/users")).withHeader("Content-Type", equalTo("application/json"))
				.willReturn(aResponse().withStatus(201).withHeader("Content-Type", "application/json")
						.withBodyFile("mockuser.json"))

		);
	}

}
