
package responseValidation;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.concurrent.TimeUnit;

public class verifyResponseTimeTest {
	
	@Test
	public void verifyTime() {
		
		Response resp = given()
			.get("http://49.249.28.218:8091/projects");
		resp.then().assertThat().log().all();
		 long timetaken = resp.time();
		 System.out.println(timetaken);
		 long timetakeninSec=resp.timeIn(TimeUnit.SECONDS);
		 System.out.println(timetakeninSec);
		 
		 resp.then().assertThat().time(Matchers.lessThan(800L));
		 
		 resp.then().assertThat().time(Matchers.greaterThan(200L));
		 
		 resp.then().assertThat().time(Matchers.both(Matchers.lessThan(900L)).and(Matchers.greaterThan(300L)));
	}

}
