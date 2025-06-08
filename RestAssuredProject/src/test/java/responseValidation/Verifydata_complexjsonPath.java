package responseValidation;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;

public class Verifydata_complexjsonPath {
	
	@Test
	public void verifyData() {
		
		Response resp = given().get("http://49.249.28.218:8091/projects-paginated");
		
		resp.then().log().all();
		
		List<String> lst = JsonPath.read(resp.asString(), "content[*].projectId");
		for(String data:lst) {
			
			System.out.println(data);
		}
		
		List<String> lst1 = JsonPath.read(resp.asString(), "content[*].[?(@.projectName=='qwerty1234578768')].projectId");
		
		String actualProjectId = lst1.get(0);
		
		Assert.assertEquals(actualProjectId, "TY_RPOJ_98788975");
		  
	}

}
