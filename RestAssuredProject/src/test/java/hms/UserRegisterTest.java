package hms;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.*;

public class UserRegisterTest {
	
	
	@Test
	public void userRegister() {
		
		String ReqPayload="\"{  \\r\\n\"\r\n"
				+ "					+ \"\\\"Email\\\":\\\"test@123\\\",\\r\\n\"\r\n"
				+ "					+ \"\\\"Password\\\":\\\"patient\\\",\\r\\n\"\r\n"
				+ "					+ \"\\\"Password Again\\\":\\\"patient\\\",\\r\\n\"\r\n"
				+ "					+ \"\\\"Full Name\\\":\\\"Test1\\\",\\r\\n\"\r\n"
				+ "					+ \"\\\"Address\\\":\\\"Banashankari\\\",\\r\\n\"\r\n"
				+ "					+ \"\\\"City\\\":\\\"Bangalore\\\"\\r\\n\"\r\n"
				+ "					+ \"}\"";
		
		 Response resp = given()
			.contentType(ContentType.JSON)
			.body(ReqPayload)
		.when()
			.post("http://49.249.28.218:8081/AppServer/Hospital_Management_System/userRegister");
		 resp.then()
			.assertThat().statusCode(201)
			.assertThat().time(Matchers.lessThan(1100L))
			.assertThat().contentType(ContentType.JSON)
			.assertThat().statusLine("HTTP/1.1 200 OK")
			.log().all();
		 
		//String USER1 = resp.jsonPath().get("Username");
		
		 resp.then()
		 	.assertThat().body("Username", Matchers.equalTo("SANU"));
		
			
	}
	
	

}
