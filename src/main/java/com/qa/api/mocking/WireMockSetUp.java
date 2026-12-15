package com.qa.api.mocking;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;

public class WireMockSetUp {
	
	private static WireMockServer server;
	
	
	public static void startWireMockServer() {
		int portNumber = 6060;
		server = new WireMockServer(portNumber);
		WireMock.configureFor("localhost", portNumber);
		server.start();
	}
	
	public static void stopWireMockServer() {
		server.stop();
	}

}
