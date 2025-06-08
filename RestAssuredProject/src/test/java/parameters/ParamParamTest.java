package parameters;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class ParamParamTest {
	
	@Test
	public void path() {
		
		given()
			.formParam("teamSize",10)
			.log().all()
			.when()
				.get("http://49.249.28.218:8091/project")
				//.get("http://49.249.28.218:8091/project?teamSize=10")
			.then()
				.log().all();
	}

}
