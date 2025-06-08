package com.sample.curd.withBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;


public class SampletetForCreate {

	@Test
	public void postDataToServer() {

		JSONObject jObj= new JSONObject();
		jObj.put("createdBy", "Sanu");
		jObj.put("status", "Created");
		jObj.put("teamsize", 10);
		jObj.put("projectName", "Orange_11");
		
		given()
			.contentType(ContentType.JSON)
			.body(jObj.toJSONString())
		.when()
			.post("http://49.249.28.218:8091/addProject")
		.then()
			.assertThat().statusCode(201)
			.log().all();
		
		
			
	}

}
