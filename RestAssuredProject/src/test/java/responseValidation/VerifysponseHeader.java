package responseValidation;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured .*;

public class VerifysponseHeader {
	
	@Test
	public void verifyHeader() {
		
		
		Response resp = given() 
				.log().all()
			.get("https://reqres.in/api/users?page=2");
		
		resp.then()
				.log().all();
//		resp.then()
//				.assertThat().contentType(ContentType.JSON);
//		resp.then()
//			.assertThat().statusCode(200);
//		resp.then()
//				.assertThat().statusLine("HTTP/1.1 200 OK");
//		resp.then()
//				.assertThat().header("Connection", "keep-alive");
	}

}
