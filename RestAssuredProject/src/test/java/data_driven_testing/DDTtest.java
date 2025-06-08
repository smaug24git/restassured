package data_driven_testing;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class DDTtest {
	
	@Test(dataProvider = "getdata")
	public void datatest(String pName,String Status) {
		      
		String reqPayload="{\r\n"
				+ "  \"createdBy\": \""+pName+"\",\r\n"
				+ "  \"projectName\": \"string\",\r\n"
				+ "  \"status\": \""+Status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
		
		
		given()
			.contentType(ContentType.JSON)
			.body(reqPayload)
		.when()
			.post("http://49.249.28.218:8091/addProject")
		.then()
			.log().all();
	}
	
	@DataProvider
		public Object[][] getdata() throws Throwable {
		
		excelFileUtility elib= new excelFileUtility();
		//int rowCount=elib.getRowCount("Sheet1");
		
		Object[][] objArr= new Object[10][2];
		
		for(int i=0;i<10;i++) {
			objArr[i][0]=elib.toReadDataFromExcel("Sheet1", i+1, 0);
			objArr[i][1]=elib.toReadDataFromExcel("Sheet1", i+1, 1);
		}
		return objArr;
	}
	
	
	
	
	

}
