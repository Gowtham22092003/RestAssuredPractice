package Day_3;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.http.Headers;
import io.restassured.response.Response;

public class HeadersDemo {

	@Test(priority=1)
	void testHeader()
	{
		
		given()
		
		.when()
			.get("https://www.google.com/")
		.then()
		
			.header("Content-Type","text/html; charset=ISO-8859-1")
			.and()
			.header("Content-Encoding", "gzip")
			.and()
			.header("Server", "gws")
			.log().all();
		
	}
	
	//@Test(priority=2)
	void testHeaders()
	{
		
		
		Response res=given()
		
		.when()
				.get("https://www.google.com/");
				
		
			//get single Header
			String	header_value=res.getHeader("Content-Type");
			System.out.println("Single Header Value : "+header_value);
			
			//ALL Headers Values
			
			Headers all_headers=res.getHeaders();
			
			for(Headers hd:all_headers)
			{
				System.out.println(hd.getValue());
				
			}
			
			
		
		
	}

}
