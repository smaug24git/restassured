package com.sample.curd.withoutBDD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;


public class SampletetForRead {
	
	@Test
	public void getDataFromServer() {
		
		Response resp = RestAssured.get("http://49.249.28.218:8091/projects");
		System.out.println(resp.prettyPrint()); /*prettyPrint()*==> display the response in the form of json format*/
		resp.then().assertThat().statusCode(200); // for validating status code
		resp.then().log().all();// complet response including header and body
		
	}

}
