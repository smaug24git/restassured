package postRequestType;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static  io.restassured.RestAssured.*;

public class JSONobject {
	
	@Test
	public void postDatatoServer() {
		
		JSONObject jObj= new JSONObject();
		jObj.put("createdBy", "sanu");
		jObj.put("status", "created");
		jObj.put("teamSize", 0);
		jObj.put("projectName", "oranage33333");
		
		//System.out.println(jObj.toJSONString());
		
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
