package com.sample.curd.withoutBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampletetForCreate {

	@Test
	public void postDataToServer() {

		JSONObject jObj= new JSONObject();
		jObj.put("createdBy", "Sanu");
		jObj.put("status", "Created");
		jObj.put("teamsize", 10);
		jObj.put("projectName", "Orange 1");
		
			RequestSpecification req = RestAssured.given()	;
			req.contentType(ContentType.JSON);
			req.body(jObj.toJSONString());
			
			Response resp = req.post("http://49.249.28.218:8091/addProject");
				resp.then().assertThat().statusCode(201);
				resp.then().log().all();

	}

}
