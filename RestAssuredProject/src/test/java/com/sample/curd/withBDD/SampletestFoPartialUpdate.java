package com.sample.curd.withBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class SampletestFoPartialUpdate {

	@Test
	public void postDataToServer() {
		JSONObject jObj= new JSONObject();
		
		jObj.put("projectName", "tuntuna11");
		
		given()
		.contentType(ContentType.JSON)
		.body(jObj.toJSONString())
		
		.when()
			.patch("http://49.249.28.218:8091/project/TY_123456")
			
		.then()
		.assertThat().statusCode(200)
		.log().all();
		
			

	}

}
