package postRequestType;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class ViaHashMapTest {
	
	@Test
public void postDatatoServer() {
		
		HashMap<String, Object> map= new HashMap();
		map.put("createdBy", "sanu");
		map.put("status", "created");
		map.put("teamSize", 0);
		map.put("projectName", "oranage333");
		
		//System.out.println(jObj.toJSONString());
		
		given()
			.contentType(ContentType.JSON)
			.body(map)
		.when()
			.post("http://49.249.28.218:8091/addProject")
		.then()
			.assertThat().statusCode(201)
			.log().all();
	}

}
