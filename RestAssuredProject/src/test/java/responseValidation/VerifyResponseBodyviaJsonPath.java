 package responseValidation;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static  io.restassured.RestAssured.*;

public class VerifyResponseBodyviaJsonPath {
	
	@Test
	public void verifyBody() {
		
		Response resp = given().get("http://49.249.28.218:8091/projects-paginated");
		
		resp.then().log().all();
		
//		System.out.println( resp.jsonPath().get("numberOfElements"));
//		System.out.println(resp.jsonPath().get("pageable.sort.unsorted"));
//		System.out.println(resp.jsonPath().get("content[1].createdBy"));
		
		resp.then().assertThat().body("numberOfElements", Matchers.greaterThanOrEqualTo(20));
		resp.then().assertThat().body("pageable.sort.unsorted", Matchers.equalTo(true));
		resp.then().assertThat().body("content[1].createdBy", Matchers.equalTo("anu"));
		
		
		
	}
		

}
