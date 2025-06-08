package encryption;

import org.testng.annotations.Test;

import groovy.util.logging.Log;

import static io.restassured.RestAssured.*;

public class APIencodedTest {
	
	@Test
	public void apiEndoderANDdecoder() {
		
		given()
			.auth().preemptive().basic("rmgyantra", "rmgy@9999")
			.log().all()
		.when()
			.get("http://49.249.28.218:8091/projects")
		.then()
			.log().all();
	}

}
