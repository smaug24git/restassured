package postRequestType;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class ViaJSONFileTest {

	@Test
public void postDatatoServer() {
		
		File fObj= new File("./complexjson.json");
		//System.out.println(jObj.toJSONString());
		
		given()
			.contentType(ContentType.JSON)
			.body(fObj)
		.when()
			.post("http://49.249.28.218:8091/addProject")
		.then()
			.assertThat().statusCode(201)
			.log().all();
	}
}
