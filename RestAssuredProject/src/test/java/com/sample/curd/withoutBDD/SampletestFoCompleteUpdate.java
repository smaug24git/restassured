package com.sample.curd.withoutBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampletestFoCompleteUpdate {

	@Test
	public void postDataToServer() {

		JSONObject jObj= new JSONObject();
		jObj.put("createdBy", "Sanu");
		jObj.put("status", "Created");
		jObj.put("teamsize", 10);
		jObj.put("projectName", "new_orange1");
		
			RequestSpecification req = RestAssured.given()	;
			req.contentType(ContentType.JSON);
			req.body(jObj.toJSONString());
			
			Response resp = req.put("http://49.249.28.218:8091/project/NH_PROJ_32095");
				resp.then().assertThat().statusCode(200);
				resp.then().log().all();

	}

}
