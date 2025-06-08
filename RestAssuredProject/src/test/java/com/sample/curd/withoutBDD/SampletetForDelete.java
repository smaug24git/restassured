package com.sample.curd.withoutBDD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;


public class SampletetForDelete {
	
	@Test
	public void getDataFromServer() {
		
		Response resp = RestAssured.delete("http://49.249.28.218:8091/project/TY_123456");
		//System.out.println(resp.prettyPrint()); /*prettyPrint()*==> display the response in the form of json format*/
		resp.then().assertThat().statusCode(204); // for validating status code
		resp.then().log().all();// complet response including header and body
		
	}

}
