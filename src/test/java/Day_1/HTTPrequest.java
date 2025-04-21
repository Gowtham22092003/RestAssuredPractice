package Day_1;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;


public class HTTPrequest {
	
	int id;
	
	@Test(priority=1)
	void getUsers() 
	{
		
		given()
		
		.when()
		
		     .get("https://reqres.in/api/users?page=2")
		
		.then()
			.statusCode(200)
			.body("page",equalTo(2))
			.log().all();
	}
	
	@Test(priority=2)
	void createUsers() 
	{
		
		HashMap data=new HashMap();
		data.put("name", "Gowtham");
		data.put("job","Tester");
		
		id=given()
		
			.contentType("application/json")
			.body(data)
			
		.when()
		
			.post("https://reqres.in/api/users")
			.jsonPath().getInt("id")
			
			
			;
			
			
//		.then()
//			
//			.statusCode(201)
//			.log().all();
	}
	
	@Test(priority=3,dependsOnMethods="createUsers")
	void UpdateUser() 
	{
		
		HashMap data=new HashMap();
		data.put("name","Harish");
		data.put("Job", "Tester");
			
		given()
			.contentType("application/json")
			.body(data)
			
		.when()
			.put("https://reqres.in/api/users/"+id)
		
		.then()
			.statusCode(200)
			.log().all();			
	}
	
	@Test(priority=4)
	void DeleteUser() 
	{
		
		given()
			
			
		.when()
		
			.delete("https://reqres.in//api/users/"+id)

		.then()
			.statusCode(404)
			.log().all();
		
		
	}
	
	
	

}
