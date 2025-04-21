package Day_3;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class PathAndQueryParameters {

	// https://reqres.in/api/users?page=2&id=5
	
	
//	@Test
	void testQueryAndPathParameters()
	{
		given()
			.pathParam("mypath","users") //path parameter
			.queryParam("page", 2)// query parameter
			.queryParam("id", 5)// query parameter
		
		.when()
			.get("https://reqres.in/api/{mypath}")
		
		.then()
			.statusCode(200)
			.log().all();
		
		
	}
	
	//  Get Cookies
		@Test
		void getCookiesInfo()
		{
			
		Response res=given()
			
			.when()
				.get("https://www.google.com/");
				
			//get Single Cookie_info
		//	String Cookie_value=res.getCookie("AEC");
		//	System.out.println("Value of Cookie is =====> "+Cookie_value);
			
		//get ALL cookies values
		
		Map<String, String>  Cookies_Values=res.getCookies();
		
		//	System.out.println(Cookies_Values.keySet());
			
			for (String k:Cookies_Values.keySet()) {
				
				
			
				
				String Cookie_value=res.getCookie(k);
				System.out.println(k+"      "+Cookie_value);
			}
		}

	
}
