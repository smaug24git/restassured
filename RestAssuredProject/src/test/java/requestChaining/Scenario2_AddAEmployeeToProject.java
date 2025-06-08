package requestChaining;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoClass.EmployeePOJO;
import pojoClass.ProjectPOJO;

public class Scenario2_AddAEmployeeToProject {
		
	@Test
	public void addemployee() {
		
		Random r= new Random();
		int rNo=r.nextInt(5000);
		
		//API-1====> add project in the server
		
		ProjectPOJO pojoObj= new ProjectPOJO("sanu","created",0,"tek"+rNo);
		
		Response resp = given()
			.contentType(ContentType.JSON)
			.body(pojoObj)
			
		.when()
			.post("http://49.249.28.218:8091/addProject");
		
		resp.then()
			.log().all();
		
		// capturing data from response body
		
		String projectname = resp.jsonPath().get("projectName");
		
		//API-2===> add employee to project
			
		EmployeePOJO empObj= new EmployeePOJO("tester", "12/04/1990", "sanu@gmail.com", "user"+rNo, 18, "9988776655", projectname, "ROLE_EMPLOYEE", "user"+rNo);
		
			given()
				.contentType(ContentType.JSON)
				.body(empObj)
				
				.when()
					.get("http://49.249.28.218:8091/employees")
					
				.then()
					.assertThat().statusCode(200)
					.log().all();
				
				
		
	}
}
