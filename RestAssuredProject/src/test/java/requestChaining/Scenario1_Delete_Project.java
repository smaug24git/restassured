package requestChaining;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoClass.ProjectPOJO;

import static io.restassured.RestAssured.*;

public class Scenario1_Delete_Project {
	
	@Test
	public void deleteProject() {
		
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
		
		String projectID = resp.jsonPath().get("projectId");
		
		// API-2====> delete project
		
		given()
			.delete("http://49.249.28.218:8091/project/"+projectID)
			
			.then()
				.log().all();
		
		
		
		
	}

}
