package com.sample.curd.withBDD;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;


public class SampletetForDelete {
	
	@Test
	public void getDataFromServer() {
		
		given()
			.delete("http://49.249.28.218:8091/project/TY_123456")
			
			.then()
				.assertThat().statusCode(204)
				.log().all();
		
	}

}
